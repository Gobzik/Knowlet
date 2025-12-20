package com.knowlet.domain.service

import com.knowlet.domain.exception.ValidationException
import com.knowlet.domain.service.DemoFactory
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDateTime
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DemoFactoryTest {
    @Nested
    inner class Create {
        @Test
        fun `should create demo entity with valid data`() {
            val description = "Valid Description"
            val longDescription = "Valid Long Description"

            val result =
                DemoFactory.create(
                    description = description,
                    longDescription = longDescription,
                )

            assertNotNull(result)
            assertNotNull(result.id)
            assertEquals(description, result.description)
            assertEquals(longDescription, result.longDescription)
            assertNull(result.demoPath)
            assertFalse(result.authIntegrated)
            assertNotNull(result.createdAt)
            assertNotNull(result.updatedAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should create demo entity with all fields`() {
            val description = "Test Description"
            val longDescription = "Test Long Description"
            val demoPath = "/test/path"
            val authIntegrated = true
            val createdAt = LocalDateTime.of(2024, 1, 1, 12, 0)
            val updatedAt = LocalDateTime.of(2024, 1, 2, 12, 0)
            val deletedAt = LocalDateTime.of(2024, 1, 3, 12, 0)

            val result =
                DemoFactory.create(
                    description = description,
                    longDescription = longDescription,
                    demoPath = demoPath,
                    authIntegrated = authIntegrated,
                    createdAt = createdAt,
                    updatedAt = updatedAt,
                    deletedAt = deletedAt,
                )

            assertEquals(description, result.description)
            assertEquals(longDescription, result.longDescription)
            assertEquals(demoPath, result.demoPath)
            assertTrue(result.authIntegrated)
            assertEquals(createdAt, result.createdAt)
            assertEquals(updatedAt, result.updatedAt)
            assertEquals(deletedAt, result.deletedAt)
        }

        @Test
        fun `should create demo entity with minimal required fields`() {
            val description = "Minimal"
            val longDescription = "Minimal Long"

            val result =
                DemoFactory.create(
                    description = description,
                    longDescription = longDescription,
                )

            assertNotNull(result)
        }
    }

    @Nested
    inner class Validation {
        @Test
        fun `should throw ValidationException when description is blank`() {
            val description = ""
            val longDescription = "Valid Long Description"

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should throw ValidationException when description is whitespace only`() {
            val description = "   "
            val longDescription = "Valid Long Description"

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should throw ValidationException when description exceeds 255 characters`() {
            val description = "a".repeat(256)
            val longDescription = "Valid Long Description"

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should accept description with exactly 255 characters`() {
            val description = "a".repeat(255)
            val longDescription = "Valid Long Description"

            val result =
                DemoFactory.create(
                    description = description,
                    longDescription = longDescription,
                )

            assertEquals(255, result.description.length)
        }

        @Test
        fun `should throw ValidationException when long description is blank`() {
            val description = "Valid Description"
            val longDescription = ""

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should throw ValidationException when long description is whitespace only`() {
            val description = "Valid Description"
            val longDescription = "   "

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should throw ValidationException when long description exceeds 5000 characters`() {
            val description = "Valid Description"
            val longDescription = "a".repeat(5001)

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should accept long description with exactly 5000 characters`() {
            val description = "Valid Description"
            val longDescription = "a".repeat(5000)

            val result =
                DemoFactory.create(
                    description = description,
                    longDescription = longDescription,
                )

            assertEquals(5000, result.longDescription.length)
        }

        @Test
        fun `should throw ValidationException when both description and long description are invalid`() {
            val description = ""
            val longDescription = ""

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }

        @Test
        fun `should throw ValidationException when description too long and long description blank`() {
            val description = "a".repeat(256)
            val longDescription = ""

            val exception =
                assertThrows<ValidationException> {
                    DemoFactory.create(
                        description = description,
                        longDescription = longDescription,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid demo entity data"))
        }
    }
}
