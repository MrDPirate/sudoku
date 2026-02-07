package com.example.sudoku.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SudokuCell {
    private int value;

    @Override
    public String toString() {
        return value == 0 ? "." : String.valueOf(value);
    }
}
