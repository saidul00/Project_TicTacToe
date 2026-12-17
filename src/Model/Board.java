package Model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int dimension;
    private List<List<Cell>> matrix;

    public Board(int dimension) {
        this.dimension = dimension;
        matrix = new ArrayList<>();
        for(int i=0;i<dimension;i++){
            matrix.add(new ArrayList<>());
            for(int j=0;j<dimension;j++){
                matrix.get(i).add(new Cell(i, j));
            }
        }
    }

    public Board(Board other) {
        this.dimension = other.dimension;
        this.matrix = new ArrayList<>();
        for (int i = 0; i < other.dimension; i++) {
            List<Cell> row = new ArrayList<>();
            for (int j = 0; j < other.dimension; j++) {
                Cell originalCell = other.matrix.get(i).get(j);
                Cell copyCell = new Cell(originalCell.getRow(), originalCell.getCol());
                copyCell.setCellState(originalCell.getCellState());
                copyCell.setPlayer(originalCell.getPlayer());
                row.add(copyCell);
            }
            this.matrix.add(row);
        }
    }

    public void displayBoard(){
        for(int i=0;i<dimension;i++){
            List<Cell> cells = matrix.get(i);
            for (Cell cell : cells){
                cell.displayCell(cell);
            }
            System.out.println();
        }
    }

    public int getDimension() {
        return dimension;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public List<List<Cell>> getMatrix() {
        return matrix;
    }

    public void setMatrix(List<List<Cell>> matrix) {
        this.matrix = matrix;
    }
}
