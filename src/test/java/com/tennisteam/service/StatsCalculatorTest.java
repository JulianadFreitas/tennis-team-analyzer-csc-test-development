package com.tennisteam.service;

import com.tennisteam.model.Match;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.*;

class StatsCalculatorTest {
    private static final String FILE_PATH = "src/main/resources/matches.csv";
    @Test
    void calculateTeamWins() {
        String filePath = "src/main/resources/matches.csv";
        List<Match> matches = CSVLoader.loadMatches(FILE_PATH);
        Map<String, Integer> teamWins = StatsCalculator.calculateTeamWins(matches);
        teamWins.forEach((team, wins) -> System.out.println(team + ": " + wins));
        Map<String, Integer> expectedWins = new HashMap<>();
        expectedWins.put("Florida", 1);
        expectedWins.put("LSU", 2);
        assertEquals(expectedWins, teamWins);
    }

    @Test
    @ParameterizedTest
    @ValueSource(strings = { "Florida", "LSU" })
    void testCalculateTeamWinsTeamExists(String teamName) {
        List<Match> matches = CSVLoader.loadMatches(FILE_PATH);
        Map<String, Integer> teamWins = StatsCalculator.calculateTeamWins(matches);
        assertEquals(true, teamWins.containsKey(teamName));
    }

    @Test
    void calculatePlayerWins() {

    }


}