import java.util.*;

class Relation {
    String name;
    List<String> colName;
    List<List<String>> tuples;

    public Relation(String name, List<String> colName) {
        this.name = name;
        this.colName = colName;
        this.tuples = new ArrayList<>();
    }

    public void add(List<String> tuple) {
        if (tuple.size() != colName.size()) {
            throw new IllegalArgumentException("Tuple does not match colName size.");
        } else {
            tuples.add(tuple);
        }
    }

    // projection
    public Relation project(List<String> attribute) {
        List<Integer> indices = new ArrayList<>();
        for (String attr : attribute) {
            int idex = colName.indexOf(attr);
            if (idex == -1)
                throw new IllegalArgumentException("Attribute not found: " + attr);
            indices.add(idex);
        }
        Relation result = new Relation("ProjectResult", attribute);
        for (List<String> tuple : tuples) {
            List<String> newTuple = new ArrayList<>();
            for (int idex : indices) {
                newTuple.add(tuple.get(idex));
            }
            if (!result.tuples.contains(newTuple)) {
                result.add(newTuple);
            }
        }
        return result;
    }

    // Print
    public void print() {
        System.out.println("Relation: " + name);
        System.out.println(colName);
        for (List<String> tuple : tuples) {
            System.out.println(tuple);
        }
        System.out.println();
    }
}

public class RelaX {
    public static void main(String[] args) {

        // Define relation here
        Relation employees = new Relation("Employees", Arrays.asList("EID", "Name", "Age", "DeptID"));
        employees.add(Arrays.asList("E1", "John", "32", "D1"));
        employees.add(Arrays.asList("E2", "Alice", "28", "D2 "));
        employees.add(Arrays.asList("E3", "Bob", "29", "D1"));
        employees.add(Arrays.asList("E4", "Eve", "35", "D3"));

        // Print result
        employees.print();
    }
}
