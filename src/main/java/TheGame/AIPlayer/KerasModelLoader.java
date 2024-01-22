package TheGame.AIPlayer;


import org.deeplearning4j.nn.modelimport.keras.KerasModelImport;
import org.deeplearning4j.nn.graph.ComputationGraph;

public class KerasModelLoader {
    public static void main(String[] args) {
        try {
            // Replace with the actual path to your .h5 model file
            String modelPath = "src\\main\\java\\TheGame\\AIPlayer\\trained_cnn_model.h5"; 
            ComputationGraph model = KerasModelImport.importKerasModelAndWeights(modelPath);
            // Use the model for inference, further training, etc.
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

