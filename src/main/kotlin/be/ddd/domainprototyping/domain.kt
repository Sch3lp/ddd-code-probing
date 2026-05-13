@file:OptIn(ExperimentalUuidApi::class)

package be.ddd.domainprototyping

import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

//Start with Reservation?
class Reservation(
    val id: ReservationId = ReservationId(),
    val guestName: String,
    val reservationPeriod: Period,
    val numberOfGuests: Int,
    val guestIsCheckedIn: Boolean = false,
)

fun makeReservation(
    guestName: String,
    reservationPeriod: Period,
    numberOfGuests: Int,
    roomType: RoomType,
): CommandOutput<Reservation> {
    val reservation = Reservation(
        guestName = guestName,
        reservationPeriod = reservationPeriod,
        numberOfGuests = numberOfGuests,
    )
    return reservation to listOf(ReservationWasMade(
        reservationId = reservation.id,
        reservationPeriod = reservation.reservationPeriod,
        numberOfGuests = reservation.numberOfGuests,
        roomType = roomType,
    ))
}

fun handle(event: ReservationWasMade) : CommandOutput<Room> {
    val availableRooms: List<Room> = fetchAvailableRooms(
        reservationPeriod = event.reservationPeriod,
        numberOfGuests = event.numberOfGuests, //💡assuming the guests all want to stay in the same room
        roomType = event.roomType,
    )
    val perfectRoom = findPerfectMatch(availableRooms)
    requireNotNull(perfectRoom) // probably better to launch redo reservation events or something
    return perfectRoom to listOf(RoomWasAssigned(perfectRoom.id))
}

fun findPerfectMatch(availableRooms: List<Room>) : Room? = TODO()

fun fetchAvailableRooms(
    reservationPeriod: Period,
    numberOfGuests: Int,
    roomType: RoomType
): List<Room> = TODO()

class Room(
    val id: Uuid = Uuid.generateV7(),
    val roomName: String,
    val roomType: RoomType,
    val roomCapacity: Int,
    val dailyRecurringCleanTime: LocalDateTime,
    val occupied: Boolean,
)

enum class RoomType {
    Standard, Deluxe, Suite
}

data class Period(val from: LocalDate, val to: LocalDate) {
    init {
        require(to.isAfter(from))
    }
}

