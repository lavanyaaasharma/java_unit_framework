package tests;

import constants.MainPageNavigation;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CalendarPage;
import pages.PrintableCalendarPage;
import utils.FileUtils;

import java.io.File;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class DownloadCalendarTest extends BaseTest {

    private static final String COUNTRY = "United States";
    private static final String DOWNLOAD_DIR = "C:\\Users\\lavan\\java_unit_framework\\downloads\\";

    @Test(description = "Download Calendar PDF for United States current month")
    public void downloadCalendarTest() {
        mainPage.clickNavigationLink(MainPageNavigation.CALENDAR);
        CalendarPage calendarPage = new CalendarPage();
        calendarPage.selectCountry(COUNTRY);
        calendarPage.clickShow();
        calendarPage.clickPrintableCalendarPdf();
        PrintableCalendarPage printableCalendarPage = new PrintableCalendarPage();
        printableCalendarPage.clickMonthly();
        printableCalendarPage.clickDownloadPdfCalendar();

        File downloadedFile = new File(DOWNLOAD_DIR + getExpectedFileName());
        Assert.assertTrue(FileUtils.isFileExist(downloadedFile), "File was not downloaded: " + downloadedFile.getName());
        FileUtils.deleteFileIfExist(downloadedFile);
    }

    private String getExpectedFileName() {
        LocalDate now = LocalDate.now();
        String month = now.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        int year = now.getYear();
        return "United States " + month + " " + year + ".pdf";
    }
}