package in.sp.main.Wrapper;

import java.util.ArrayList;
import java.util.List;

import in.sp.main.Entity.Sales;

public class SalesWrapper {
    private List<Sales> salesList = new ArrayList<>();

    public List<Sales> getSalesList() {
        return salesList;
    }

    public void setSalesList(List<Sales> salesList) {
        this.salesList = salesList;
    }
}
