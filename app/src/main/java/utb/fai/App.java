package utb.fai;

public class App {

    public static void main(String[] args) {

        if (args.length < 2) {
            System.err.println("Nedostatecny pocet parametru");
            return;
        }

        String host = args[0];
        int port;

        try {
            port = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            System.err.println("Neplatny port: " + args[1]);
            return;
        }

        TelnetClient telnetClient = new TelnetClient(host, port);
        telnetClient.run();
    }
}
