package com.example.practicahilt22n.domain.model.eventModels

import com.example.practicahilt22n.domain.DomainConstantes

data class Event(
    val id: Int = DomainConstantes.EMPTY_INT,
    val name: String = DomainConstantes.EMPTY,
    val date: String = DomainConstantes.EMPTY,
    val location : String = DomainConstantes.EMPTY,
    val organizerId: Long = DomainConstantes.EMPTY_LONG
)