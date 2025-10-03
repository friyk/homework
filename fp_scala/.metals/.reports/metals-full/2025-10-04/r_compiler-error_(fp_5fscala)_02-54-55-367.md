error id: 070A509E2380FE501035850AD63641DA
file:///C:/Users/wesle/Desktop/School/Compiler/homework/fp_scala/src/main/scala/sutd/compiler/regexmatch/RegExp.scala
### java.lang.IndexOutOfBoundsException: 0

occurred in the presentation compiler.



action parameters:
offset: 475
uri: file:///C:/Users/wesle/Desktop/School/Compiler/homework/fp_scala/src/main/scala/sutd/compiler/regexmatch/RegExp.scala
text:
```scala
package sutd.compiler.regexmatch

object RegExp {
    enum RE {
        case Choice(r1:RE, r2:RE)
        case Seq(r1:RE, r2:RE)
        case Star(r:RE)
        case Epsilon
        case Letter(l:Char)
        case Phi
    }

    import RE.* 

    def eps(r:RE):Boolean = r match {
        case Choice(r1,r2) => eps(r1) || eps(r2)
        case Seq(r1,r2) => eps(r1) && eps(r2)
        case Star(_) => true
        case Epsilon => true
        case Letter(_@@) => false                 
        case Phi => false
    }

    def deriv(r:RE, l:Char):RE = r match {
        case Phi => Phi
        case Epsilon => Phi
        case Letter(c) => if (c == l) Epsilon else Phi
        case Choice(r1,r2) => Choice(deriv(r1, l), deriv(r2, l))
        case Seq(r1,r2) =>
            if (eps(r1))
                Choice(Seq(deriv(r1, l), r2), deriv(r2, l))
            else
                Seq(deriv(r1, l), r2)
        case Star(r1) => Seq(deriv(r1, l), Star(r1))
    } 

    def wordMatch(w:List[Char], r:RE):Boolean = w match {
        case Nil => eps(r)
        case l::ws => wordMatch(ws, deriv(r, l))
    }
}
```


presentation compiler configuration:
Scala version: 3.7.2-bin-nonbootstrapped
Classpath:
<WORKSPACE>\.bloop\fp_scala\bloop-bsp-clients-classes\classes-Metals-aEZNNGN-TQmtfucTQj4xPQ== [exists ], <HOME>\AppData\Local\bloop\cache\semanticdb\com.sourcegraph.semanticdb-javac.0.11.0\semanticdb-javac-0.11.0.jar [exists ], <HOME>\AppData\Local\Coursier\cache\v1\https\repo1.maven.org\maven2\org\scala-lang\scala3-library_3\3.7.2\scala3-library_3-3.7.2.jar [exists ], <HOME>\AppData\Local\Coursier\cache\v1\https\repo1.maven.org\maven2\org\scalactic\scalactic_3\3.2.10\scalactic_3-3.2.10.jar [exists ], <HOME>\AppData\Local\Coursier\cache\v1\https\repo1.maven.org\maven2\org\scala-lang\scala-library\2.13.16\scala-library-2.13.16.jar [exists ], <WORKSPACE>\.bloop\fp_scala\bloop-bsp-clients-classes\classes-Metals-aEZNNGN-TQmtfucTQj4xPQ==\META-INF\best-effort [missing ]
Options:
-feature -deprecation -Yresolve-term-conflict:package -source:future -Xsemanticdb -sourceroot <WORKSPACE> -Ywith-best-effort-tasty




#### Error stacktrace:

```
scala.collection.LinearSeqOps.apply(LinearSeq.scala:131)
	scala.collection.LinearSeqOps.apply$(LinearSeq.scala:128)
	scala.collection.immutable.List.apply(List.scala:79)
	dotty.tools.pc.InterCompletionType$.inferType(InferExpectedType.scala:94)
	dotty.tools.pc.InterCompletionType$.inferType(InferExpectedType.scala:62)
	dotty.tools.pc.completions.Completions.advancedCompletions(Completions.scala:523)
	dotty.tools.pc.completions.Completions.completions(Completions.scala:122)
	dotty.tools.pc.completions.CompletionProvider.completions(CompletionProvider.scala:139)
	dotty.tools.pc.ScalaPresentationCompiler.complete$$anonfun$1(ScalaPresentationCompiler.scala:194)
```
#### Short summary: 

java.lang.IndexOutOfBoundsException: 0