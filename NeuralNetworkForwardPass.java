public class NeuralNetworkForwardPass {

    static double relu(double x) {
        return Math.max(0, x);
    }

    static double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    public static void main(String[] args) {

        double x1 = 1.5;
        double x2 = -2.0;

        double w1 = 0.8, w2 = -0.5, b1 = 0.2;
        double w3 = 0.3, w4 = 0.9,  b2 = -0.1;

        double h1_input = (x1 * w1) + (x2 * w2) + b1;
        double h1_output = relu(h1_input);

        double h2_input = (x1 * w3) + (x2 * w4) + b2;
        double h2_output = relu(h2_input);

        double w5 = 1.2, w6 = -0.7, b3 = 0.3;

        double output_input = (h1_output * w5) + (h2_output * w6) + b3;
        double final_output = sigmoid(output_input);

        System.out.println("Input Layer:");
        System.out.println("x1 = " + x1 + ", x2 = " + x2);

        System.out.println("\nHidden Layer:");
        System.out.println("Neuron 1 output = " + h1_output);
        System.out.println("Neuron 2 output = " + h2_output);

        System.out.println("\nOutput Layer:");
        System.out.println("Final Output = " + final_output);
    }
}
