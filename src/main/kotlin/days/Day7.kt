package days

import Utils

class Day7 : Day {
    override val number: Int
        get() = 7

    override fun part1(): String {
        val instructions = Utils.getInputAsLines(number).map(Instruction::parse)
        val shovel = resolve("SHOVEL", instructions)
        return "${shovel.x},${shovel.y}"
    }

    override fun part2(): String {
        val instructions = Utils.getInputAsLines(number).map(Instruction::parse)
        val x = resolve("X", instructions)
        return "${x.x},${x.y}"
    }

    fun resolve(target: String, instructions: List<Instruction>): Instruction.Absolute {
        val resolved = mutableMapOf<String, Instruction.Absolute>()
        instructions.filterIsInstance<Instruction.Absolute>().forEach { resolved[it.id] = it }

        var changed: Boolean

        do {
            changed = false

            for (instruction in instructions) {
                when (instruction) {
                    is Instruction.Absolute -> Unit
                    is Instruction.Relative -> {
                        val absolute = resolved[instruction.id]
                        val reference = resolved[instruction.reference]

                        when {
                            absolute == null && reference != null -> {
                                resolved[instruction.id] = instruction.toAbsolute(reference)
                                changed = true
                            }

                            absolute != null && reference == null -> {
                                resolved[instruction.reference] = instruction.toReference(absolute)
                                changed = true
                            }
                        }
                    }

                    is Instruction.Between -> {
                        val midpoint = resolved[instruction.id]
                        val ref1 = resolved[instruction.reference1]
                        val ref2 = resolved[instruction.reference2]

                        when {
                            midpoint == null && ref1 != null && ref2 != null -> {
                                resolved[instruction.id] = instruction.toAbsolute(ref1, ref2)
                                changed = true
                            }

                            midpoint != null && ref1 != null && ref2 == null -> {
                                resolved[instruction.reference2] = instruction.toReference2(midpoint, ref1)
                                changed = true
                            }

                            midpoint != null && ref1 == null && ref2 != null -> {
                                resolved[instruction.reference1] = instruction.toReference1(midpoint, ref2)
                                changed = true
                            }
                        }
                    }
                }
            }
        } while (changed)

        return resolved[target] ?: error("Could not resolve $target")
    }
}

sealed class Instruction(open val id: String) {
    data class Absolute(override val id: String, val x: Int, val y: Int) : Instruction(id)

    data class Relative(override val id: String, val x: Int, val y: Int, val reference: String) : Instruction(id) {
        fun toAbsolute(ref: Absolute) = Absolute(id, ref.x + x, ref.y + y)

        fun toReference(absolute: Absolute) = Absolute(reference, absolute.x - x, absolute.y - y)
    }

    data class Between(override val id: String, val reference1: String, val reference2: String) : Instruction(id) {
        fun toAbsolute(ref1: Absolute, ref2: Absolute) = Absolute(id, (ref1.x + ref2.x) / 2, (ref1.y + ref2.y) / 2)

        fun toReference1(midpoint: Absolute, ref2: Absolute) =
            Absolute(reference1, 2 * midpoint.x - ref2.x, 2 * midpoint.y - ref2.y)

        fun toReference2(midpoint: Absolute, ref1: Absolute) =
            Absolute(reference2, 2 * midpoint.x - ref1.x, 2 * midpoint.y - ref1.y)
    }

    companion object {
        fun parse(line: String): Instruction {
            if (line.contains("is at")) {
                // Absolute
                val split = line.split(' ')
                val id = split[0]
                val coordinates = split[3].split(",").map(String::toInt)
                return Absolute(id, coordinates[0], coordinates[1])
            } else if (line.contains("from")) {
                // Relative
                val split = line.split(' ')
                val id = split[0]
                val coordinates = split[2].split(",").map(String::toInt)
                val reference = split[4]
                return Relative(id, coordinates[0], coordinates[1], reference)
            } else {
                // Between
                // D is between E and B
                val split = line.split(' ')
                val id = split[0]
                val ref1 = split[3]
                val ref2 = split[5]
                return Between(id, ref1, ref2)
            }
        }
    }
}