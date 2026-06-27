package Service.implement;

import bfhl.example.bfhl_api.DTO.BfhlRequest;
import bfhl.example.bfhl_api.DTO.BfhlResponse;

public interface BfhlServiceimp implements BfhlService {
    private static final String Full_Name="JOHN_DOE";
    private static final String EMAIL="john@xyz.com";
    private static final String ROLL_NUMBER="ABCD1234";
    @override
    public BfhlResponse processData(BfhlRequest request){
        List<String> data=request.getData();
        List<String> odd_numbers=new ArrayList<>();
        List<String> even_numbers=new ArrayList<>();
         List<String> special_characters=new ArrayList<>();
        List<String> all_alphabets=new ArrayList<>();
        int sum=0;
        for(String item:data){
            if(isNumeric(item)){
                int num=Integer.parseInt(item);
                if(num%2==0){
                    evenNumbers.add(item);
                }
                else{
                    oddNumbers.add(items);
                }
                sum+=num;
            } else if (isAlphabetic(item)) {
                alphabets.add(item.toUpperCase());
                allAlphabets.add(item);
            } else {
                specialCharacters.add(item);
            }
        }

        String userId = generateUserId();
        String concatString = generateConcatString(allAlphabets);

        return BfhlResponse.builder()
                .is_success(true)
                .user_id(userId)
                .email(EMAIL)
                .roll_number(ROLL_NUMBER)
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabetic(String str) {
        return str.matches("[a-zA-Z]+");
    }
}

    

    
