@file:OptIn(ExperimentalUuidApi::class)

package be.ddd.domainprototyping

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

data class EntityId<T>(private val value: Uuid = Uuid.generateV7())

typealias DomainEvents = List<DomainEvent>
typealias CommandOutput<T> = Pair<T, DomainEvents>

sealed interface DomainEvent

