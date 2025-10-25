package com.nerfthisdev.islabbackend.repo

import com.nerfthisdev.islabbackend.model.Organization
import com.nerfthisdev.islabbackend.model.Person
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.model.enums.Status
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface WorkerRepository : JpaRepository<Worker, Long> {
    fun countByRatingLessThan(rating: Double): Long


    fun findByName(name: String, pageable: Pageable): Page<Worker>

    fun findByNameContainingIgnoreCase(substr: String, pageable: Pageable): Page<Worker>

    @Query("""
        select w.status 
        from Worker w 
        group by w.status 
        having count(w) = 1
    """)
    fun findUniqueStatuses(): Set<Status>


}

interface OrganizationRepository : JpaRepository<Organization, Long>

interface PersonRepository : JpaRepository<Person, Long>
