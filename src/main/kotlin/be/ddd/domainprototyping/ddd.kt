@file:OptIn(ExperimentalUuidApi::class)

package be.ddd.domainprototyping

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class EntityId<T>(private val value: Uuid = Uuid.generateV7())

typealias DomainEvents = List<DomainEvent>
typealias CommandOutput<T> = Pair<T, DomainEvents>

sealed interface DomainEvent

typealias ReservationId = EntityId<Reservation>

data class ReservationWasMade(
    val reservationId: ReservationId,
    val reservationPeriod: Period,
    val numberOfGuests: Int,
    val roomType: RoomType,
) : DomainEvent

data class RoomWasAssigned(val id: Uuid) : DomainEvent