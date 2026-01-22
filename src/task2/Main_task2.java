package task2;

public class Main_task2 {
    public static void main(String[] args) throws InterruptedException {

        RingBuffer<String> inputBuffer = new RingBuffer<>(20);
        RingBuffer<String> outputBuffer = new RingBuffer<>(20);

        for (int i = 1; i <= 5; i++) {
            int producerId = i;
            Thread producer = new Thread(() -> {
                int msgIndex = 1;
                try {
                    while (true) {
                        inputBuffer.add("Thread " + producerId + " created message " + msgIndex++);
                    }
                } catch (InterruptedException ignored) {
                }
            });
            producer.setDaemon(true);
            producer.start();
        }

        for (int i = 1; i <= 2; i++) {
            int workerId = i;
            Thread translator = new Thread(() -> {
                try {
                    while (true) {
                        String text = inputBuffer.get();
                        outputBuffer.add("Thread " + workerId + " processed: " + text);
                    }
                } catch (InterruptedException ignored) {
                }
            });
            translator.setDaemon(true);
            translator.start();
        }

        for (int i = 0; i < 100; i++) {
            System.out.println(outputBuffer.get());
        }

        System.out.println("Done!");
    }
}
