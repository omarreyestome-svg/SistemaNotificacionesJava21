public class Main {

    public static void main(String[] args) {

        Notification[] notifications = {

                new EmailNotification(
                        "juan@empresa.com",
                        "Promoción",
                        "50% de descuento"),

                new SmsNotification(
                        "5512345678",
                        "Tu código es 1234"),

                new PushNotification(
                        "abc123xyz987",
                        "Nuevo mensaje"),

                new EmailNotification(
                        "maria@gmail.com",
                        "Bienvenida",
                        "Gracias por registrarte"),

                new SmsNotification(
                        "5587654321",
                        "Pago realizado"),

                new PushNotification(
                        "token9988",
                        "Actualización disponible")
        };

        int correos = 0;
        int sms = 0;
        int push = 0;

        for (Notification n : notifications) {

            switch (n) {

                case EmailNotification e -> correos++;

                case SmsNotification s -> sms++;

                case PushNotification p -> push++;
            }

        }

        System.out.println("========= RESUMEN =========");
        System.out.println("Correos enviados: " + correos);
        System.out.println("SMS enviados: " + sms);
        System.out.println("Push enviados: " + push);
        System.out.println("Total: " + notifications.length);

    }

}