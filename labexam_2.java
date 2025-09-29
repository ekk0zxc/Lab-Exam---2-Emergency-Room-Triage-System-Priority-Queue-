import java.util.PriorityQueue;

    class Patient implements Comparable<Patient> {
        private String name;
        private int priority;
        private String condition;
        private String arrivalTime;

        public Patient(String name, int priority, String condition, String arrivalTime) {
            this.name = name;
            this.priority = priority;
            this.condition = condition;
            this.arrivalTime = arrivalTime;
        }

        public int getPriority() {
            return priority;
        }

        public String getName() {
            return name;
        }

        public String getCondition() {
            return condition;
        }

        public String getArrivalTime() {
            return arrivalTime;
        }

        @Override
        public int compareTo(Patient other) {
            // Order first by priority (lower number = higher priority)
            if (this.priority != other.priority) {
                return Integer.compare(this.priority, other.priority);
            } else {
                // If same priority, order by arrival time
                return this.arrivalTime.compareTo(other.arrivalTime);
            }
        }

        @Override
        public String toString() {
            return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";
        }
    }

    class ERQueue {
        private PriorityQueue<Patient> queue;

        public ERQueue() {
            queue = new PriorityQueue<>();
        }

        public void arrive(String name, int priority, String condition, String time) {
            Patient newPatient = new Patient(name, priority, condition, time);
            queue.add(newPatient);
        }

        public void treatNext() {
            System.out.println("\n>>> Treating patient now...");
            Patient treated = queue.poll();
            if (treated != null) {
                System.out.println("Treated: " + treated);
            } else {
                System.out.println("No patients to treat.");
            }
        }

        public void displayQueue() {
            System.out.println("\n=== UPDATED QUEUE ===");
            System.out.println("Patients Waiting: " + queue.size());

            // Copy queue to temporary PQ to show sorted output
            PriorityQueue<Patient> temp = new PriorityQueue<>(queue);
            int i = 1;
            while (!temp.isEmpty()) {
                Patient p = temp.poll();
                System.out.println(i + ". " + p);
                i++;
            }
        }
    }

    public class labexam_2 {
        public static void main(String[] args) {
            ERQueue er = new ERQueue();

            // Test case:
            er.arrive("Pedro Cruz", 1, "Head injury - NOW UNCONSCIOUS ⚠️", "23:52");
            er.arrive("Carlos Mendoza", 2, "Compound fracture - leg", "23:50");
            er.arrive("Lisa Wang", 2, "Severe asthma attack", "23:56");
            er.arrive("Maria Santos", 3, "Deep laceration on arm", "23:48");
            er.arrive("Ana Lim", 4, "Sprained ankle", "23:49");

            er.displayQueue();
            er.treatNext();
            er.displayQueue();
        }
    }


