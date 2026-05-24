package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

	   public static String captureScreenshot(WebDriver driver,
               String screenshotName)
{

  File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

  String path = System.getProperty("user.dir")+ "/screenshots/" + screenshotName + ".png";

    try {
    Files.copy(src.toPath(),
    Paths.get(path));
    } 
 catch (IOException e) {

   e.printStackTrace();
    }

    return path;
    }	
      }
