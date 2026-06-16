

void main() {
    // Dados de treino: x (entrada), y (saída esperada)
    // Exemplo: Prever preço de casa com base no tamanho (simplificado)
    double[] x = {1, 2, 3, 4, 5};
    double[] y = {2, 4, 6, 8, 10}; // y = 2x

    double learningRate = 0.01;
    double weight = 0.0; // Inclinação da reta
    double bias = 0.0;   // Intercepto (ponto onde a reta corta o eixo Y)
    int epochs = 1000;   // Quantas vezes o modelo vai "treinar"

    // Treinamento (Gradiente Descendente)
    int n = x.length;
    for (int i = 0; i < epochs; i++) {
        double weightGradient = 0;
        double biasGradient = 0;

        for (int j = 0; j < n; j++) {
            double prediction = weight * x[j] + bias;
            double error = prediction - y[j];
            
            weightGradient += error * x[j];
            biasGradient += error;
        }

        // Atualização dos parâmetros
        weight -= learningRate * (weightGradient / n);
        bias -= learningRate * (biasGradient / n);
    }

    // Testando o modelo
    double input = 10;
    double result = weight * input + bias;
    System.out.printf("Para x = %.1f, o modelo previu y = %.2f%n", input, result);
    System.out.printf("Modelo final: y = %.4fx + %.4f%n", weight, bias);
    }
