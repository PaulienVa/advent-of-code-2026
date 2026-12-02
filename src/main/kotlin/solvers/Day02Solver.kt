package solvers

class Day02Solver: Solver("Day02") {
    private val waypoints = "roygbv"

    override fun part1(): Int {
        val travelInstruction = lines.reduce { acc, string ->  "$acc$string"}
        var distance = 0
        var startingPosition = 0
        var previousWaypoint = 'r'
        for (char in travelInstruction) {
            distance += if (waypoints.indexOf(previousWaypoint) >= waypoints.indexOf(char)){
                6 + (waypoints.indexOf(char) - waypoints.indexOf(previousWaypoint))
            } else {
                waypoints.indexOf(char) - waypoints.indexOf(previousWaypoint)
            }
            previousWaypoint = char
        }
        return distance
    }

    override fun part2(): Int {
        TODO("Not yet implemented")
    }
}