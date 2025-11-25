case class HotelRecord(
                      hotelName: Option [String], hotelType: Option[String], city: Option[String], country: Option [String], originCountry: Option[String], arrivalDate: Option[String],
                      staysInWeekendNights: Option[Int], stayInWeekNights: Option[Int], adults: Option[Int], children: Option[Int], babies: Option [Int], meal: Option[String],
                      marketSegment: Option[String], distributionChannel: Option[String], isRepeatedGuest: Option[Int], previousCancellations: Option[Int], previousBookingsNotCanceled: Option[Int], reservedRoomType: Option[String],
                      assignedRoomType: Option[String], bookingChanges: Option[Int], depositType: Option[String], agent: Option[String], company: Option[String], daysInWaitingList: Option[Int],
                      CustomerType: Option[String], adr: Option [Double], requiredCarParkingSpaces: Option[Int], totalSpecialRequest: Option[Int], reservationStatus: Option [Int], reservationStatusDate: Option[String],
                      price: Option [Double], discount: Option[Double], profitMargin: Option[Double])