package com.knowlet.domain.service

import com.knowlet.domain.exception.ValidationException
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PublicationEntityFactoryTest {
    @Nested
    inner class Create {
        @Test
        fun `should create publication entity with valid data`() {
            val name = "Test Publication"
            val description = "Valid Description"
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val result =
                PublicationFactory.create(
                    name = name,
                    description = description,
                    authorId = authorId,
                    demoId = demoId,
                )

            assertNotNull(result)
            assertNotNull(result.id)
            assertEquals(name, result.name)
            assertEquals(description, result.description)
            assertEquals(authorId, result.authorId)
            assertEquals(demoId, result.demoId)
            assertNotNull(result.createdAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should generate unique UUID for each publication`() {
            val name = "Test Publication"
            val description = "Valid Description"
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val result1 =
                PublicationFactory.create(
                    name = name,
                    description = description,
                    authorId = authorId,
                    demoId = demoId,
                )
            val result2 =
                PublicationFactory.create(
                    name = name,
                    description = description,
                    authorId = authorId,
                    demoId = demoId,
                )

            assertTrue(result1.id != result2.id)
        }
    }

    @Nested
    inner class Validation {
        @Test
        fun `should throw ValidationException when description is blank`() {
            val name = "Test Publication"
            val description = ""
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val exception =
                assertThrows<ValidationException> {
                    PublicationFactory.create(
                        name = name,
                        description = description,
                        authorId = authorId,
                        demoId = demoId,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid publication entity data"))
        }

        @Test
        fun `should throw ValidationException when description is whitespace only`() {
            val name = "Test Publication"
            val description = "   "
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val exception =
                assertThrows<ValidationException> {
                    PublicationFactory.create(
                        name = name,
                        description = description,
                        authorId = authorId,
                        demoId = demoId,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid publication entity data"))
        }

        @Test
        fun `should throw ValidationException when description exceeds 255 characters`() {
            val name = "Test Publication"
            val description = "a".repeat(256)
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val exception =
                assertThrows<ValidationException> {
                    PublicationFactory.create(
                        name = name,
                        description = description,
                        authorId = authorId,
                        demoId = demoId,
                    )
                }
            assertTrue(exception.message!!.contains("Invalid publication entity data"))
        }

        @Test
        fun `should accept description with exactly 255 characters`() {
            val name = "Test Publication"
            val description = "a".repeat(255)
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val result =
                PublicationFactory.create(
                    name = name,
                    description = description,
                    authorId = authorId,
                    demoId = demoId,
                )

            assertEquals(255, result.description.length)
        }

        @Test
        fun `should accept valid description`() {
            val name = "Test Publication"
            val description = "This is a valid description"
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()

            val result =
                PublicationFactory.create(
                    name = name,
                    description = description,
                    authorId = authorId,
                    demoId = demoId,
                )

            assertEquals(description, result.description)
        }
    }
}
