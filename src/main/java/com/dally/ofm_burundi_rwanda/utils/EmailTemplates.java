package com.dally.ofm_burundi_rwanda.utils;


public class EmailTemplates {

    // Email verification template (like the one in your image)
    public static String getVerificationEmailTemplate(String name, String verificationLink) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Verify Your Email</title>\n" +
                "</head>\n" +
                "<body style=\"margin: 0; padding: 0; font-family: Arial, sans-serif; background-color: #f5f5f5;\">\n" +
                "    <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\">\n" +
                "        <tr>\n" +
                "            <td align=\"center\" style=\"padding: 40px 0;\">\n" +
                "                <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"90%\" style=\"max-width: 400px; background-color: #ffffff; border-radius: 8px; box-shadow: 0px 0px 15px rgba(0,0,0,0.05);\">\n" +
                "                    <tr>\n" +
                "                        <td align=\"center\" style=\"padding: 30px 30px 20px 30px;\">\n" +
                "                            <div style=\"width: 60px; height: 60px; border-radius: 6px; background-color: #000; display: flex; align-items: center; justify-content: center; margin-bottom: 10px;\">\n" +
                "                                <img src=\"https://your-website.com/images/logo.png\" alt=\"Logo\" width=\"40\" style=\"display: block;\">\n" +
                "                            </div>\n" +
                "                            <h2 style=\"margin: 20px 0 10px 0; color: #333333;\">Please verify your email ☺️</h2>\n" +
                "                            <p style=\"margin: 0; padding: 0; font-size: 16px; line-height: 24px; color: #666666; text-align: center;\">\n" +
                "                                To use X, click the verification button. This helps keep your account secure.\n" +
                "                            </p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td align=\"center\" style=\"padding: 20px 30px;\">\n" +
                "                            <a href=\"" + verificationLink + "\" style=\"background-color: #3366ff; color: white; padding: 12px 30px; text-decoration: none; border-radius: 4px; font-weight: bold; display: inline-block; font-size: 14px;\">Verify my account</a>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 0 30px 30px 30px; font-size: 14px; line-height: 20px; color: #666666; text-align: center;\">\n" +
                "                            <p>You're receiving this email because you have an account in X. If you are not sure why you're receiving this, please contact us by replying to this email.</p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"background-color: #f5f5f5; padding: 20px; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 12px; line-height: 18px; color: #888888; text-align: center;\">\n" +
                "                            Email specialists use X's intuitive tool to design emails for desktop and mobile, and let our smart algorithm generate HTML for use in their ESPs.\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                </table>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "</body>\n" +
                "</html>";
    }

    // Newsletter subscription confirmation template
    public static String getNewsletterConfirmationTemplate(String name, String email) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>Newsletter Subscription Confirmed</title>\n" +
                "</head>\n" +
                "<body style=\"margin: 0; padding: 0; font-family: Arial, sans-serif; background-color: #f5f5f5;\">\n" +
                "    <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\">\n" +
                "        <tr>\n" +
                "            <td align=\"center\" style=\"padding: 40px 0;\">\n" +
                "                <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"90%\" style=\"max-width: 400px; background-color: #ffffff; border-radius: 8px; box-shadow: 0px 0px 15px rgba(0,0,0,0.05);\">\n" +
                "                    <tr>\n" +
                "                        <td align=\"center\" style=\"padding: 30px 30px 20px 30px;\">\n" +
                "                            <div style=\"width: 60px; height: 60px; border-radius: 6px; background-color: #000; display: flex; align-items: center; justify-content: center; margin-bottom: 10px;\">\n" +
                "                                <img src=\"https://your-website.com/images/logo.png\" alt=\"Logo\" width=\"40\" style=\"display: block;\">\n" +
                "                            </div>\n" +
                "                            <h2 style=\"margin: 20px 0 10px 0; color: #333333;\">Welcome to our Newsletter! 📮</h2>\n" +
                "                            <p style=\"margin: 0; padding: 0; font-size: 16px; line-height: 24px; color: #666666; text-align: center;\">\n" +
                "                                Thank you for subscribing to the The Order of Friars Minor, The Autonomous Custody of Our Lady of KIBEHO Burundi-Rwanda newsletter, " + name + ".\n" +
                "                            </p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 0 30px 20px 30px;\">\n" +
                "                            <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\" style=\"background-color: #f9f9f9; border-radius: 6px;\">\n" +
                "                                <tr>\n" +
                "                                    <td style=\"padding: 20px; font-size: 14px; line-height: 20px; color: #666666;\">\n" +
                "                                        <p style=\"margin-top: 0;\"><strong>What you'll receive:</strong></p>\n" +
                "                                        <ul style=\"margin-bottom: 0; padding-left: 20px;\">\n" +
                "                                            <li>Monthly updates on our activities</li>\n" +
                "                                            <li>Special announcements and events</li>\n" +
                "                                            <li>Resources and articles</li>\n" +
                "                                            <li>Community highlights</li>\n" +
                "                                        </ul>\n" +
                "                                    </td>\n" +
                "                                </tr>\n" +
                "                            </table>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td align=\"center\" style=\"padding: 0px 30px 30px 30px;\">\n" +
                "                            <a href=\"https://your-website.com/preferences\" style=\"background-color: #3366ff; color: white; padding: 12px 30px; text-decoration: none; border-radius: 4px; font-weight: bold; display: inline-block; font-size: 14px;\">Manage preferences</a>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 0 30px 30px 30px; font-size: 14px; line-height: 20px; color: #666666; text-align: center;\">\n" +
                "                            <p>If you did not subscribe to this newsletter, please <a href=\"https://api.ofm-rwanda-burundi.org/api/newsletter/unsubscribe?email="+email+"\" style=\"color: #3366ff; text-decoration: none;\">click here to unsubscribe</a>.</p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"background-color: #f5f5f5; padding: 20px; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 12px; line-height: 18px; color: #888888; text-align: center;\">\n" +
                "                            &copy; 2025 The Order of Friars Minor, The Autonomous Custody of Our Lady of KIBEHO Burundi-Rwanda. All rights reserved.<br>\n" +
                "                            <a href=\"https://ofm-rwanda-burundi.org\" style=\"color: #666666; text-decoration: none;\">Privacy Policy</a> | <a href=\"https://ofm-rwanda-burundi.org\" style=\"color: #666666; text-decoration: none;\">Terms of Service</a>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                </table>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "</body>\n" +
                "</html>";
    }

    // Contact form submission confirmation template
    public static String getContactFormConfirmationTemplate(String name, String subject, String message) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>We've Received Your Message</title>\n" +
                "</head>\n" +
                "<body style=\"margin: 0; padding: 0; font-family: Arial, sans-serif; background-color: #f5f5f5;\">\n" +
                "    <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\">\n" +
                "        <tr>\n" +
                "            <td align=\"center\" style=\"padding: 40px 0;\">\n" +
                "                <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"90%\" style=\"max-width: 400px; background-color: #ffffff; border-radius: 8px; box-shadow: 0px 0px 15px rgba(0,0,0,0.05);\">\n" +
                "                    <tr>\n" +
                "                        <td align=\"center\" style=\"padding: 30px 30px 20px 30px;\">\n" +
                "                            <div style=\"width: 60px; height: 60px; border-radius: 6px; background-color: #000; display: flex; align-items: center; justify-content: center; margin-bottom: 10px;\">\n" +
                "                                <img src=\"https://your-website.com/images/logo.png\" alt=\"Logo\" width=\"40\" style=\"display: block;\">\n" +
                "                            </div>\n" +
                "                            <h2 style=\"margin: 20px 0 10px 0; color: #333333;\">Message Received! ✓</h2>\n" +
                "                            <p style=\"margin: 0; padding: 0; font-size: 16px; line-height: 24px; color: #666666; text-align: center;\">\n" +
                "                                Thank you for contacting The Order of Friars Minor, The Autonomous Custody of Our Lady of KIBEHO Burundi-Rwanda, " + name + ".\n" +
                "                            </p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 0 30px 20px 30px;\">\n" +
                "                            <p style=\"margin: 0 0 15px 0; font-size: 15px; line-height: 22px; color: #666666;\">\n" +
                "                                We've received your message regarding <strong>\"" + subject + "\"</strong> and will get back to you shortly.\n" +
                "                            </p>\n" +
                "                            <table border=\"0\" cellpadding=\"0\" cellspacing=\"0\" width=\"100%\" style=\"background-color: #f9f9f9; border-radius: 6px;\">\n" +
                "                                <tr>\n" +
                "                                    <td style=\"padding: 15px; font-size: 14px; line-height: 20px; color: #666666;\">\n" +
                "                                        <p style=\"margin: 0;\"><strong>Your message:</strong></p>\n" +
                "                                        <p style=\"margin: 10px 0 0 0;\">" + message.replace("\n", "<br>") + "</p>\n" +
                "                                    </td>\n" +
                "                                </tr>\n" +
                "                            </table>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"padding: 0 30px 30px 30px; font-size: 14px; line-height: 20px; color: #666666; text-align: center;\">\n" +
                "                            <p>Our team typically responds within 1-2 business days. For urgent matters, please call us at <a href=\"tel:+250795608038\" style=\"color: #3366ff; text-decoration: none;\">+250795608038</a>.</p>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                    <tr>\n" +
                "                        <td style=\"background-color: #f5f5f5; padding: 20px; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 12px; line-height: 18px; color: #888888; text-align: center;\">\n" +
                "                            &copy; 2025 The Order of Friars Minor, The Autonomous Custody of Our Lady of KIBEHO Burundi-Rwanda. All rights reserved.<br>\n" +
                "                            <a href=\"https://ofm-rwanda-burundi.org\" style=\"color: #666666; text-decoration: none;\">Privacy Policy</a> | <a href=\"https://ofm-rwanda-burundi.org\" style=\"color: #666666; text-decoration: none;\">Terms of Service</a>\n" +
                "                        </td>\n" +
                "                    </tr>\n" +
                "                </table>\n" +
                "            </td>\n" +
                "        </tr>\n" +
                "    </table>\n" +
                "</body>\n" +
                "</html>";
    }
}