package io.github.riy4nk.universalextractor.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class TrackSearchRequestTest {
    @Test
    fun acceptsValidRequest() {
        val request = TrackSearchRequest(query = "ambient", pageSize = 20)

        assertEquals("ambient", request.query)
        assertEquals(20, request.pageSize)
    }

    @Test
    fun rejectsBlankQuery() {
        assertFailsWith<IllegalArgumentException> {
            TrackSearchRequest(query = " ")
        }
    }

    @Test
    fun rejectsOutOfRangePageSize() {
        assertFailsWith<IllegalArgumentException> {
            TrackSearchRequest(query = "ambient", pageSize = 100)
        }
    }
}
