package Service;
import  example.bfhl_api.DTO.BfhlRequest;
import example.bfhl_api.DTO.BfhlResponse;
public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}
