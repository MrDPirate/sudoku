package com.example.sudoku.controller;

import com.example.sudoku.model.Sudoku;
import com.example.sudoku.service.SudokuSolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sudoku")
public class SudokuController {
    @Autowired
    private SudokuSolver solver;

    @GetMapping()
    public String Solve() {
        try {
            Sudoku game = new Sudoku();
            game.loadBoard("/Users/mrdpirate/Documents/GA/projects/sudoku/src/main/java/com/example/sudoku/files/puzzle.txt"); // Reads input

            int[][] raw = game.getRawGrid();
            if (solver.solve(raw)) {
                game.updateFromRaw(raw);
                game.printBoard(); // Displays ASCII in console
                game.saveBoard("/Users/mrdpirate/Documents/GA/projects/sudoku/src/main/java/com/example/sudoku/files/puzzle.solution.txt"); // Saves solution
                return "Puzzle solved and saved!";
            }
            return "No solution found.";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
