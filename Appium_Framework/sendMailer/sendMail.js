const minimist = require("minimist");
const nodemailer = require("nodemailer");
const fs = require("fs");

// Read arguments from Jenkins
const args = minimist(process.argv.slice(2));

function renderTemplate(template, data) {
  return template.replace(/{{(.*?)}}/g, (_, key) => data[key.trim()] || "");
}

// Load email template
let template = fs.readFileSync("emailTemplate.html", "utf8");

// Replace placeholders dynamically
const html = renderTemplate(template, args);

// Prepare Nodemailer
const transporter = nodemailer.createTransport({
  service: "gmail",
  auth: {
    user: "nas5@indiamart.com",
    pass: "sozl spmo laqz cluc"
  }
});

// Email options
const mailOptions = {
  from: "Jenkins Automation <nas5@indiamart.com>",
  to: args.to,
  subject: args.subject,
  html: html,
  attachments: args.attachmentPath
    ? [
        {
          filename: "ExtentReport.html",
          path: args.attachmentPath
        }
      ]
    : []
};

// Send mail
transporter.sendMail(mailOptions, (error, info) => {
  if (error) console.error("ERROR:", error);
  else console.log("SUCCESS:", info.response);
});
