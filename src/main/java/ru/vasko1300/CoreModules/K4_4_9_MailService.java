package ru.vasko1300.CoreModules;

import java.text.MessageFormat;
import java.util.logging.Logger;

public class K4_4_9_MailService {
    public static final String AUSTIN_POWERS = "Austin Powers";
    public static final String WEAPONS = "weapons";
    public static final String BANNED_SUBSTANCE = "banned substance";

    // Интерфейс: сущность, которую можно отправить по почте.
    // У такой сущности можно получить от кого и кому направляется письмо.
    public static interface Sendable {
        String getFrom();
        String getTo();
    }
    // Абстрактный класс, который позволяет абстрагировать логику хранения источника и получателя письма
    // в соответствующих полях класса.
    public static abstract class AbstractSendable implements Sendable {

        protected final String from;
        protected final String to;

        public AbstractSendable(String from, String to) {
            this.from = from;
            this.to = to;
        }

        @Override
        public String getFrom() {
            return from;
        }

        @Override
        public String getTo() {
            return to;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            AbstractSendable that = (AbstractSendable) o;

            if (!from.equals(that.from)) return false;
            if (!to.equals(that.to)) return false;

            return true;
        }
    }
    // Письмо, текст которой можно получить с помощью метода `getMessage`
    public static class MailMessage extends AbstractSendable {

        private final String message;

        public MailMessage(String from, String to, String message) {
            super(from, to);
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            if (!super.equals(o)) return false;

            MailMessage that = (MailMessage) o;

            if (message != null ? !message.equals(that.message) : that.message != null) return false;

            return true;
        }
    }
    // Посылка, содержимое которой можно получить с помощью метода `getContent`
    public static class MailPackage extends AbstractSendable {
        private final Package content;

        public MailPackage(String from, String to, Package content) {
            super(from, to);
            this.content = content;
        }

        public Package getContent() {
            return content;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            if (!super.equals(o)) return false;

            MailPackage that = (MailPackage) o;

            if (!content.equals(that.content)) return false;

            return true;
        }

    }
    // Класс, который задает посылку. У посылки есть текстовое описание содержимого и целочисленная ценность.
    public static class Package {
        private final String content;
        private final int price;

        public Package(String content, int price) {
            this.content = content;
            this.price = price;
        }

        public String getContent() {
            return content;
        }

        public int getPrice() {
            return price;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            Package aPackage = (Package) o;

            if (price != aPackage.price) return false;
            if (!content.equals(aPackage.content)) return false;

            return true;
        }
    }
    // Интерфейс, задающий класс, который может каким-либо образом обработать почтовый объект
    public static interface MailService {
        Sendable processMail(Sendable mail);
    }
    // Класс, в котором скрыта логика настоящей почты
    public static class RealMailService implements MailService {

        @Override
        public Sendable processMail(Sendable mail) {
            // Здесь описан код настоящей системы отправки почты.
            return mail;
        }
    }

    public static class UntrustworthyMailWorker implements MailService {
        private MailService[] mailServices;
        private RealMailService realMailService;
        public UntrustworthyMailWorker(MailService[] mailServices) {
            this.mailServices = mailServices;
            this.realMailService = getRealMailService();
        }

        public RealMailService getRealMailService() {
            return new RealMailService();
        }

        @Override
        public Sendable processMail(Sendable mail) {
            for (MailService mailService : mailServices) {
                mail = mailService.processMail(mail);
            }
            return realMailService.processMail(mail);
        }
    }

    public static class Spy implements MailService {
        private final Logger logger;
        public Spy(Logger logger) {
            this.logger = logger;
        }

        @Override
        public Sendable processMail(Sendable mail) {
            if (mail instanceof MailMessage mailMessage) {
                if (mailMessage.getFrom().equals(AUSTIN_POWERS) || mailMessage.getTo().equals(AUSTIN_POWERS)) {
                    logger.warning(MessageFormat.format(
                            "Detected target mail correspondence: from {0} to {1} \"{2}\"",
                            mailMessage.getFrom(),
                            mailMessage.getTo(),
                            mailMessage.getMessage()
                    ));
                    return mail;
                } else {
                    logger.info(MessageFormat.format(
                            "Usual correspondence: from {0} to {1}",
                            mailMessage.getFrom(),
                            mailMessage.getTo()
                    ));
                    return mail;
                }
            }
            return mail;
        }
    }

    public static class Thief implements MailService {
        int interest;
        int stolenValue = 0;
        public Thief(int interest) {
            this.interest = interest;
        }

        public int getStolenValue() {
            return stolenValue;
        }

        @Override
        public Sendable processMail(Sendable mail) {
            if (mail instanceof MailPackage mailPackage && mailPackage.getContent().getPrice() >= interest) {
                stolenValue += mailPackage.getContent().getPrice();
                Package aPackage = new Package("stones instead of "
                        + mailPackage.getContent().getContent(), 0);
                Sendable fakeMail = new MailPackage(mailPackage.getFrom(), mailPackage.getTo(), aPackage);
                return fakeMail;
            }
            return mail;
        }
    }

    public static class Inspector implements MailService {

        @Override
        public Sendable processMail(Sendable mail) {
            if (mail instanceof MailPackage mailPackage &&
                    (mailPackage.getContent().getContent().contains(WEAPONS) || mailPackage.getContent().getContent().contains(BANNED_SUBSTANCE))) {
                throw new IllegalPackageException();
            }
            if (mail instanceof MailPackage mailPackage && mailPackage.getContent().getContent().contains("stones")) {
                throw new StolenPackageException();
            }
            return mail;
        }
    }

    public static class IllegalPackageException extends RuntimeException {
        public IllegalPackageException() {
            super();
        }
        public IllegalPackageException(String message) {
            super(message);
        }
        public IllegalPackageException(Throwable cause) {
            super(cause);
        }
        public IllegalPackageException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static class StolenPackageException extends RuntimeException {
        public StolenPackageException() {
            super();
        }
        public StolenPackageException(String message) {
            super(message);
        }
        public StolenPackageException(Throwable cause) {
            super(cause);
        }
        public StolenPackageException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void main(String[] args) {
        Logger logger = Logger.getLogger("Spy");
        MailService spy = new Spy(logger);
        MailService thief = new Thief(1000);
        MailService inspector = new Inspector();
        MailService[] mailServices = {spy, thief, inspector};
        MailService untrustworthyMailWorker = new UntrustworthyMailWorker(mailServices);
        Sendable[] mails = new Sendable[10];
        mails[0] = new MailMessage("John", "Ivan", "Hello Ivan!");
        mails[1] = new MailMessage("John", "Ivan", "Hello Ivan!");
        mails[2] = new MailMessage("John", "Ivan", "Hello Ivan!");
        mails[3] = new MailMessage("John", "Ivan", "Hello Ivan!");
    }
}
