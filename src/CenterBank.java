public class CenterBank {
    public static void main(String[] args) {
        Bank ofbBank = new OFBBank();
        Bank nbuBank = new NBUBank();
        Bank kapitalBank = new KapitalBank();

        ofbBank.rate();
        nbuBank.rate();
        kapitalBank.rate();
        kapitalBank.getMsg();
    }
}
