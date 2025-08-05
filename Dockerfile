FROM bellsoft/liberica-openjdk-alpine:21
WORKDIR /home/seleniumCode
ADD target/docker-resources	./
ENTRYPOINT java -DHUB_HOST=${HUB_HOST} -cp "libs/*" org.testng.TestNG testng.xml