import java.util.*;

class Employee {
    int empNo;
    double hourlyRate;

    public Employee(int empNo, double hourlyRate) {
        this.empNo = empNo;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String toString() {
        return "EmpNo: " + empNo + ", Rate: " + hourlyRate;
    }
}

class MinHeap {
    private List<Employee> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        Employee temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void insert(Employee e) {
        heap.add(e);
        int i = heap.size() - 1;

        while (i > 0 && heap.get(parent(i)).empNo > heap.get(i).empNo) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public void delete(int empNo) {
        int index = -1;

        for (int i = 0; i < heap.size(); i++) {
            if (heap.get(i).empNo == empNo) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Employee not found");
            return;
        }

        swap(index, heap.size() - 1);
        heap.remove(heap.size() - 1);
        heapify(index);
    }

    private void heapify(int i) {
        int smallest = i;
        int left = left(i);
        int right = right(i);

        if (left < heap.size() && heap.get(left).empNo < heap.get(smallest).empNo)
            smallest = left;

        if (right < heap.size() && heap.get(right).empNo < heap.get(smallest).empNo)
            smallest = right;

        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }

    public List<Employee> heapSort() {
        List<Employee> copy = new ArrayList<>(heap);
        List<Employee> sorted = new ArrayList<>();

        MinHeap tempHeap = new MinHeap();
        for (Employee e : copy) {
            tempHeap.insert(e);
        }

        while (!tempHeap.heap.isEmpty()) {
            sorted.add(tempHeap.heap.get(0));
            tempHeap.delete(tempHeap.heap.get(0).empNo);
        }

        return sorted;
    }

    public void display() {
        for (Employee e : heap) {
            System.out.println(e);
        }
    }
}

public class EmployeeHeap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MinHeap heap = new MinHeap();

        // Example input
        int[] empNos = {7, 2, 5, 4, 3, 8, 1, 10};
        double[] rates = {11.50, 9.50, 8.50, 11.50, 8.0, 10.50, 12.0, 9.0};

        for (int i = 0; i < empNos.length; i++) {
            heap.insert(new Employee(empNos[i], rates[i]));
        }

        int choice;
        do {
            System.out.println("\n1. Insert\n2. Delete\n3. Display Heap\n4. Sort & Display\n0. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter employee number: ");
                    int empNo = sc.nextInt();
                    System.out.print("Enter hourly rate: ");
                    double rate = sc.nextDouble();
                    heap.insert(new Employee(empNo, rate));
                    break;

                case 2:
                    System.out.print("Enter employee number to delete: ");
                    int delNo = sc.nextInt();
                    heap.delete(delNo);
                    break;

                case 3:
                    heap.display();
                    break;

                case 4:
                    List<Employee> sorted = heap.heapSort();
                    System.out.println("\nSorted Employees:");
                    for (Employee e : sorted) {
                        System.out.println(e);
                    }
                    break;
            }

        } while (choice != 0);

        sc.close();
    }
}