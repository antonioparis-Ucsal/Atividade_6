package br.com.mariojp.solid.dip;

public class EmailNotifier {
	
	private final MailSender Me;

	public EmailNotifier() {
        if ("true".equalsIgnoreCase(System.getProperty("DRY_RUN"))) {
            this.Me = new NoopMailSender();
        } else {
            this.Me = new SmtpClient();
        }
    }
	public void welcome(User user) {
		if ("true".equalsIgnoreCase(System.getProperty("DRY_RUN"))) {
			// Estado inicial: ainda assim usa SMTP real (bug proposital)
		}
		
	}
	
}
