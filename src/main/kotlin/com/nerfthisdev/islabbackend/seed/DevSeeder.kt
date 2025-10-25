package com.nerfthisdev.islabbackend.seed

import com.nerfthisdev.islabbackend.fixtures.Fixtures
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.repo.WorkerRepository
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Profile("dev")
@Component
class DevSeeder(
    private val workerRepo: WorkerRepository
) : ApplicationRunner {

    @Transactional
    override fun run(args: ApplicationArguments?) {
        seed(500)
    }

    @Transactional
    fun seed(count: Int = 500) {
        if (workerRepo.count() > 0) return

        val orgPool = List(20) { Fixtures.organization() }
        val personPool = List(100) { Fixtures.person() }

        val batch = ArrayList<Worker>(100)
        repeat(count) {
            val coords = Fixtures.coordinates()
            val org = orgPool.random()
            val person = personPool.random()

            batch += Fixtures.worker(coords = coords, org = org, p = person)

            if (batch.size >= 100) {
                workerRepo.saveAll(batch)
                batch.clear()
            }
        }
        if (batch.isNotEmpty()) workerRepo.saveAll(batch)
    }
}
