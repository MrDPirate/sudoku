package com.example.sudoku.model;

import com.example.sudoku.exception.InvalidCharacterException;
import com.example.sudoku.exception.SudokuFileNotFoundException;
import org.springframework.context.annotation.Scope;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@Scope("prototype")
public class Sudoku {
    private SudokuCell[][] grid = new SudokuCell[9][9];

    //Read
    public void loadBoard(String filename) throws SudokuFileNotFoundException, InvalidCharacterException {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filename));
            for (int row = 0; row < 9; row++) {
                String[] values = lines.get(row).trim().split("\\s+");
                for (int col = 0; col < 9; col++) {
                    int val = values[col].equals(".") ? 0 : Integer.parseInt(values[col]);
                    if (val < 0 || val > 9) throw new InvalidCharacterException("Invalid digit: " + val);
                    grid[row][col] = new SudokuCell(val);
                }
            }
        } catch (IOException e) {
            throw new SudokuFileNotFoundException("Could not find file: " + filename);
        } catch (NumberFormatException e) {
            throw new InvalidCharacterException("File contains non-numeric characters.");
        }
    }

    //Save
    public void saveBoard(String filename) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                sb.append(grid[row][col].getValue()).append(" ");
            }
            sb.append("\n");
        }
        Files.write(Paths.get(filename), sb.toString().getBytes());
    }

    //Print
    public void printBoard() {
        for (int row = 0; row < 9; row++) {
            if (row % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int col = 0; col < 9; col++) {
                if (col % 3 == 0) System.out.print("| ");
                System.out.print(grid[row][col] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    //Get
    public int[][] getRawGrid() {
        int[][] raw = new int[9][9];
        for (int row = 0; row < 9; row++)
            for (int col = 0; col < 9; col++) raw[row][col] = grid[row][col].getValue();
        return raw;
    }

    //Update
    public void updateFromRaw(int[][] solved) {
        for (int row = 0; row < 9; row++)
            for (int col = 0; col < 9; col++) grid[row][col].setValue(solved[row][col]);
    }
}
