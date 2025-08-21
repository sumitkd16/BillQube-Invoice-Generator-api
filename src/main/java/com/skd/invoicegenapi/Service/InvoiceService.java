package com.skd.invoicegenapi.Service;

import com.skd.invoicegenapi.Entity.Invoice;
import com.skd.invoicegenapi.Repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InvoiceService {


  private final InvoiceRepository invoiceRepository;

    private final InvoiceRepository invoiceRepositor;

    public Invoice saveInvoice(Invoice invoice){
        //log.info("Saving invoice: {}", invoice);
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> fetchInvoices(String clerkId){
        return invoiceRepository.findByClerkId(clerkId);
    }

    public void removeInvoice(String invoiceId, String clerkId){
        Invoice existingInvoice = invoiceRepository.findByClerkIdAndId(clerkId, invoiceId)
                .orElseThrow(()-> new RuntimeException("Invoice not found: "+invoiceId));
        invoiceRepository.delete(existingInvoice);
    }

}
