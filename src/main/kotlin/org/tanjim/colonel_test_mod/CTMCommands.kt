package org.tanjim.colonel_test_mod
import com.mojang.brigadier.context.CommandContext
import net.minecraft.server.command.ServerCommandSource
import net.minecraft.text.Text

@Suppress("unused") //intelliJ may not track colonel
object CTMCommands {
    @JvmStatic
    fun greet(context: CommandContext<ServerCommandSource>): String {
        return "Hello, ${context.source.name}!"
    }
    @JvmStatic
    fun addNumbers(a: Int, b: Int, context: CommandContext<ServerCommandSource>) : String{
       return "$a+$b=${a + b}"
    }
    @JvmStatic
    fun doMath(a: Int, operator: String, b: Int, context: CommandContext<ServerCommandSource>):String{
        if(operator == "/" && b == 0){
            return "Cannot divide by zero"
        }
        val result = when(operator){
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> a / b
            else -> null
        }
        if(result == null){
            return "Unknown operator $operator"
        } else {
           return "$a $operator $b = $result"
        }
    }
}