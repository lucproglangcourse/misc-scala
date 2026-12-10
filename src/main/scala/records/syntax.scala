package records

/**
  * An abstract superclass for concrete Statement implementation classes.
  */
abstract class Statement

/**
  * A binary statement with two non-null children.
  */
abstract class BinaryStatement extends Statement

/**
  * Syntax for applicative (side-effect-free) statements.
  */
case class Constant(value: Int) extends Statement
case class Plus(left: Statement, right: Statement) extends BinaryStatement
case class Minus(left: Statement, right: Statement) extends BinaryStatement
case class Times(left: Statement, right: Statement) extends BinaryStatement
case class Div(left: Statement, right: Statement) extends BinaryStatement

/**
  * Syntax for imperative statements, that is, those that are interesting because of their
  * side effects.
  */
case class Variable(name: String) extends Statement
case class Sequence(statements: Statement*) extends Statement
case class While(guard: Statement, body: Statement) extends BinaryStatement
case class Assignment(left: Statement, right: Statement) extends BinaryStatement

/**
  * Syntax for statements for creating and using records.
  */
case class New(clazz: Clazz) extends Statement
case class Selection(receiver: Statement, field: String) extends Statement

/**
  * Syntax for record types. Not part of the Statement hierarchy
  * because they appear only as arguments to New Statements.
  */
case class Clazz(fields: String*)
