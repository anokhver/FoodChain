package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.comunication.Observer;
import cz.cvut.fel.omo.proccesesData.reports.SecurityReportGenerator;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.parties.interfaces.Party;
import cz.cvut.fel.omo.parties.interfaces.PartyType;
import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.storage.StorageStrategy;
import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Random;
import java.util.logging.Level;

public class Consumer extends Party implements RequestSender, Observer
{
    private final RequestSender sender = new BasicSender();

    private final int observerPriority = 4;
    private final int moneyEarnedPerTick = 2;
    public Consumer(StorageStrategy storageStrategy, int money, SecurityReportGenerator securityReportGenerator)
    {
        super(PartyType.enCONSUMER, "consumerCon.json", storageStrategy, money, securityReportGenerator);
    }

    @Override
    public Transaction sendRequest(Request request)
    {
        return sender.sendRequest(request);
    }

    private void generateRequest()
    {
        Random random = new Random();

        ProductType productType = ProductType.values()[random.nextInt(ProductType.values().length)];
        int quantity = random.nextInt(10) + 1;
        int price = random.nextInt(20) + 1;

        if (price > money)
            return;

        Request request = new Request(this, productType, quantity, price);
        SingletonLogger.getInstance().log(Level.INFO, "Consumer created request for " + quantity + " " + productType.toString() + " \n");
        Transaction requestResult = sendRequest(request);
        if (requestResult==null)
        {
            SingletonLogger.getInstance().log(Level.INFO, "Request rejected\n");
        }
        else
        {
            SingletonLogger.getInstance().log(Level.INFO, "Request accepted\n");
        }

    }

    private void earnMoney()
    {
        money+=moneyEarnedPerTick;
    }

    @Override
    public int getPriotiry()
    {
        return observerPriority;
    }

    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.Tick)
        {
            earnMoney();
            generateRequest();

            //TODO remove this
            try {
                PrintStream out = new PrintStream(new FileOutputStream("certifitates.txt"));
                this.getStorage().getAllConsignments().forEach(consignment -> {
                    out.println("All certificates for one consignment:");
                    consignment.printAllCertificates(out);
                });
            } catch (FileNotFoundException e)
            {
                e.printStackTrace();
            }

        }
    }


    /*  TODO list of requests every tick will geenrate new request
    *   if reuests returns unwanted and undone resent it after some time
    */

}
