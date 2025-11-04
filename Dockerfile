# ------------------------------
# 1. Use official Tomcat image (based on Jakarta EE 10)
# ------------------------------
FROM tomcat:11-jdk21

# ------------------------------
# 2. Remove default ROOT app (optional)
# ------------------------------
RUN rm -rf /usr/local/tomcat/webapps/ROOT

# ------------------------------
# 3. Copy your WAR file to Tomcat webapps
# ------------------------------
COPY target/demo.war /usr/local/tomcat/webapps/demo.war

# ------------------------------
# 4. Expose Tomcat port
# ------------------------------
EXPOSE 8080

# ------------------------------
# 5. Start Tomcat when container runs
# ------------------------------
CMD ["catalina.sh", "run"]
