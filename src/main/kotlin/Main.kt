//Curso Kotlin Philipp Lackner

/*KOTLIN
* Kotlin é uma linguagem de programação moderna, de tipagem estática, criada pela JetBrains (a empresa do IntelliJ IDEA).
* Foi lançada em 2011 e chegou à versão 1.0 em 2016. Roda na JVM (Java Virtual Machine), então usa o mesmo ecossistema do Java,
* mas também compila para JavaScript e código nativo (Kotlin/Native), além de Kotlin Multiplatform para compartilhar código entre apps Android,
* iOS, desktop e web. Em 2019, o Google passou a tratá-la como linguagem preferencial para Android.*/

/*VANTAGENS
* Sintaxe enxuta. Escreve-se menos código que em Java;
* Null safety. O compilador evita muitos erros de "NullPointerException";
* Interoperável com Java. Usa bibliotecas Java sem adaptação;
* Recursos modernos. Traz funções de extensão, data classes e corrotinas para programação assíncrona;
* Oficial no Android. O Google recomenda Kotlin para novos apps desde 2019;
* Multiplataforma. Pode compartilhar lógica entre Android, iOS, backend e web;
* Ferramentas de qualidade. Boa integração com IntelliJ IDEA e Android Studio.*/




/*TIPOS DE DADOS
* String: texto. Ex.: val nome: String = "Gustavo"
* Int: números inteiros. Ex.: val idade: Int = 19
* Float: decimais de precisão simples. Ex.: val altura: Float = 1.75f
* Double: decimais de precisão dupla (padrão para decimais). Ex.: val preco: Double = 9.99
* Boolean: verdadeiro ou falso. Ex.: val ativo: Boolean = true
* Long: inteiros grandes. Ex.: val populacao: Long = 214000000L
* Char: um único caractere. Ex.: val letra: Char = 'A'*/



//var - pode ser alterado; variável mutável
//val - não pode ser alterada; variável imutável


///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

fun main() {
    val x = 12
    val y = 11
    val areBothEven = y % 2 == 0 || x % 2 == 0 && x +y == 25
    println("Is x an even number? ${areBothEven}")
}






