package dev.teamuts.vertical.persistence.common.exception

class DatabaseException : RuntimeException {
  constructor(message: String?, cause: Throwable? = null) : super(message, cause)
}
