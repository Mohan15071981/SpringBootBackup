package momessaging.com.learns_pring_boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CurrencyController {
    //@Autowired
    private final CurrencyServiceConfiguration currencyServiceConfiguration;
    @Autowired
    CurrencyController(CurrencyServiceConfiguration currencyServiceConfiguration){
       this. currencyServiceConfiguration=currencyServiceConfiguration;
    }
    @RequestMapping("/currency-controller")
    CurrencyServiceConfiguration RetrieveCurrency(){
        return currencyServiceConfiguration ;
}


}
