package com.nerfthisdev.islabbackend.testsupport

import com.nerfthisdev.islabbackend.fixtures.Fixtures
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status

    object WorkersFixtures {
        fun worker(
            name: String = "John Doe",
            position: Position? = null,
            status: Status? = null
        ): Worker {
            val coords = Fixtures.coordinates()
            val org = Fixtures.organization()
            val p = Fixtures.person()
            val w = Fixtures.worker(coords = coords, org = org, p = p)

            // вручную применяем переданные параметры
            w.name = name
            if (position != null) w.position = position
            if (status != null) w.status = status

            return w
        }
    }