package com.knowlet.application.exception


open class ApplicationException(message: String) : RuntimeException(message)

class DemoAppAlreadyExistsException(message: String) : ApplicationException(message)
