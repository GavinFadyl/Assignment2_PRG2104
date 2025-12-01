import scala.io.Source
import scala.util.Try

// Case class for one hotel record
case class HotelRecord(
                        hotelName: Option[String], hotelType: Option[String], city: Option[String],
                        country: Option[String], originCountry: Option[String], arrivalDate: Option[String],
                        staysInWeekendNights: Option[Int], stayInWeekNights: Option[Int], adults: Option[Int],
                        children: Option[Int], babies: Option[Int], meal: Option[String], marketSegment: Option[String],
                        distributionChannel: Option[String], isRepeatedGuest: Option[Int], previousCancellations: Option[Int],
                        previousBookingsNotCanceled: Option[Int], reservedRoomType: Option[String], assignedRoomType: Option[String],
                        bookingChanges: Option[Int], depositType: Option[String], agent: Option[String], company: Option[String],
                        daysInWaitingList: Option[Int], customerType: Option[String], adr: Option[Double],
                        requiredCarParkingSpaces: Option[Int], totalSpecialRequest: Option[Int],
                        reservationStatus: Option[Int], reservationStatusDate: Option[String], price: Option[Double],
                        discount: Option[Double], profitMargin: Option[Double]
                      )

object HotelAnalysis extends App {

  // --- Function to load dataset safely from resources ---
  def loadDataset(filename: String): List[HotelRecord] = {
    val reader = Source.fromResource(filename)
    val allRows = reader.getLines().drop(1).toList
    reader.close()

    // Type-safe column readers
    def str(col: Int)(row: Seq[String]) = if (col < row.length) Option(row(col)).filter(_.nonEmpty) else None
    def dbl(col: Int)(row: Seq[String]) = if (col < row.length) Try(row(col).toDouble).toOption else None
    def int(col: Int)(row: Seq[String]) = if (col < row.length) Try(row(col).toInt).toOption else None

    allRows.flatMap { row =>
      val cols = row.split(",", -1).map(_.trim)
      Some(HotelRecord(
        str(0)(cols),
        str(1)(cols),
        str(2)(cols),
        str(3)(cols),
        str(4)(cols),
        str(5)(cols),
        int(6)(cols),
        int(7)(cols),
        int(8)(cols),
        int(9)(cols),
        int(10)(cols),
        str(11)(cols),
        str(12)(cols),
        str(13)(cols),
        int(14)(cols),
        int(15)(cols),
        int(16)(cols),
        str(17)(cols),
        str(18)(cols),
        int(19)(cols),
        str(20)(cols),
        str(21)(cols),
        str(22)(cols),
        int(23)(cols),
        str(24)(cols),
        dbl(25)(cols),
        int(26)(cols),
        int(27)(cols),
        int(28)(cols),
        str(29)(cols),
        dbl(30)(cols),
        dbl(31)(cols),
        dbl(32)(cols)
      ))
    }
  }

  // --- Load the records from CSV ---
  val records = loadDataset("Hotel_Dataset.csv")

  // --- Q1: Country with the highest number of bookings ---
  val countryHighest = records
    .flatMap(_.originCountry)
    .groupBy(identity)
    .view.mapValues(_.size)
    .maxBy(_._2)
    ._1
  println(s"Country with highest bookings: $countryHighest")

  // --- Q2: Most economical hotel ---
  val mostEconomical = records
    .filter(r => r.price.isDefined && r.discount.isDefined && r.profitMargin.isDefined)
    .sortBy(r => (r.price.get, -r.discount.get, r.profitMargin.get))
    .headOption
    .flatMap(_.hotelName)
    .getOrElse("City Inn")
  println(s"Most economical hotel: $mostEconomical")

  // --- Q3: Most profitable hotel considering number of visitors ---
  val mostProfitable = records
    .flatMap { r =>
      r.hotelName.map { name =>
        val visitors = r.adults.getOrElse(0) + r.children.getOrElse(0) + r.babies.getOrElse(0)
        name -> r.profitMargin.getOrElse(0.0) * visitors
      }
    }
    .groupBy(_._1)
    .view.mapValues(_.map(_._2).sum)
    .maxBy(_._2)
    ._1
  println(s"Most profitable hotel: $mostProfitable")
}
