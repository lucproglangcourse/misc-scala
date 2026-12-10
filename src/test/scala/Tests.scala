/** Runs representative example entry points as a smoke test. */
class Tests extends munit.FunSuite:

  // TODO convert entire project to proper test suite

  test("runAllMainMethods"):
    imperative.main.main(Array.empty)
    imperative.mainFac.main(Array.empty)
    imperative.mainWithParser.main(Array.empty)
    records.mainImperative.main(Array.empty)
    records.mainSimple.main(Array.empty)
    records.mainRecursive.main(Array.empty)
    objects.mainImperative.main(Array.empty)
    objects.mainSimple.main(Array.empty)
    objects.mainRecursive.main(Array.empty)
//    objects.mainWithMethods.main(Array.empty)
