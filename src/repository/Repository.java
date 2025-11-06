package repository;

import exceptions.MyException;
import exceptions.RepositoryException;
import model.ProgramState;

import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {

    private final List<ProgramState> programs;
    private int currentIndex; //should it be final? doesn't it need to change with the program

    public Repository(ProgramState initialProgram) {
        this.programs = new ArrayList<>();
        this.programs.add(initialProgram);
        this.currentIndex = 0;
    }

    @Override
    public ProgramState getCrtPrg() throws MyException {
        if(this.currentIndex >= programs.size())
            throw new RepositoryException("Repository: No such program");
        return programs.get(this.currentIndex);
    }

    @Override
    public void setCrtPrg(ProgramState program) {
        if(currentIndex < programs.size()){
            this.programs.set(this.currentIndex, program);
        } else {
            this.programs.add(program);
        }
    }

    @Override
    public String toString() {
        return "Repository: " + this.programs.size() + " programs, current: " + this.currentIndex;
    }
}
