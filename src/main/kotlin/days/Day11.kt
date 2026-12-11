package days

class Day11 : Day {
    override val number: Int
        get() = 11

    override fun part1(): String {
        val asmInstructions = Utils.getInputAsLines(number)
            .map(AsmInstruction::parse)

        return AsmInstruction.eval(2026, asmInstructions).toString()
    }

    override fun part2(): String {
        return ""
    }
}


sealed class AsmInstruction {
    data class AccPlus(val value: Long) : AsmInstruction()
    data class MinusAcc(val value: Long) : AsmInstruction()
    data class IfThen(val nestedInstruction: AsmInstruction, val comparator: Char, val value: Long) : AsmInstruction()

    companion object {
        fun parse(line: String): AsmInstruction {
            val cleaned = line.split(' ')

            if (!cleaned.contains("if")) {
                // "Normal" instructions

                return if (cleaned.contains("+")) {
                    // AccPlus
                    AccPlus(cleaned.last().toLong())
                } else {
                    // MinusAcc
                    MinusAcc(cleaned[2].toLong())
                }
            } else {
                val instructionBeforeIf = line.substringBefore("if").trimEnd()
                val ogInstruction = parse(instructionBeforeIf)
                val afterIf = line.substringAfter("if").trim().split(' ')

                return IfThen(ogInstruction, afterIf[1][0], afterIf.last().toLong())
            }
        }

        fun eval(currentValue: Long, instructions: List<AsmInstruction>): Long {
            var acc = currentValue

            for (instruction in instructions) {
                if (instruction is AccPlus) {
                    acc += instruction.value
                } else if (instruction is MinusAcc) {
                    acc = instruction.value - acc
                } else if (instruction is IfThen) {
                    if (instruction.comparator == '>' && acc > instruction.value) {
                        // Run
                        if (instruction.nestedInstruction is AccPlus) {
                            acc += instruction.nestedInstruction.value
                        } else if (instruction.nestedInstruction is MinusAcc) {
                            acc = instruction.nestedInstruction.value - acc
                        }
                    } else if (instruction.comparator == '<' && acc < instruction.value) {
                        // Run
                        if (instruction.nestedInstruction is AccPlus) {
                            acc += instruction.nestedInstruction.value
                        } else if (instruction.nestedInstruction is MinusAcc) {
                            acc = instruction.nestedInstruction.value - acc
                        }
                    }
                }
            }

            return acc
        }
    }
}
