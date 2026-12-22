package jp.co.sss.lms.ct.f03_report;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * 結合テスト レポート機能
 * ケース07
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース07 受講生 レポート新規登録(日報) 正常系")
public class Case07 {

	/** 前処理 */
	@BeforeAll
	static void before() {
		createDriver();
		goTo("http://localhost:8080/lms");
	}

	/** 後処理 */
	@AfterAll
	static void after() {
		closeDriver();
	}

	@Test
	@Order(1)
	@DisplayName("テスト01 トップページURLでアクセス")
	void test01() {
		//ログインボタンの確認
		WebElement loginElement = webDriver.findElement(By.cssSelector("input[class='btn btn-primary']"));
		assertEquals("ログイン",loginElement.getAttribute("value"));
		//タイトルの確認
		assertEquals("ログイン | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(2)
	@DisplayName("テスト02 初回ログイン済みの受講生ユーザーでログイン")
	void test02() {
		//IDの入力
		WebElement idElement = webDriver.findElement(By.id("loginId"));
		idElement.clear(); // 初期値をクリア
		idElement.sendKeys("StudentAA01");
		//PWの入力
		WebElement passElement = webDriver.findElement(By.id("password"));
		passElement.clear();
		passElement.sendKeys("PassAA01Test");
		//ログインボタンをクリック
		WebElement loginElement = webDriver.findElement(By.cssSelector("input[class='btn btn-primary']"));
		loginElement.click();
		//タイトルの確認
		assertEquals("コース詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 未提出の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {
		
		List<WebElement> tables = webDriver.findElements(By.tagName("tr"));
		// 未提出の研修行を探して詳細ボタンをクリック
		for (WebElement table : tables) {
			//下部にスクロール
			//上部のバーにかぶらないように100p引く
			int navi = 100;
			scrollTo(String.valueOf(table.getLocation().getY()-navi));
		    List<WebElement> cells = table.findElements(By.cssSelector("td[class='w10per']"));
		    //未提出の研修日の詳細ボタンをクリック
		    if (!cells.isEmpty() && cells.get(0).getText().contains("未提出")) {
		        WebElement detailElement = table.findElement(By.cssSelector("input[value='詳細']"));
		        detailElement.click();
		        break;
		    }
		}
		
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("セクション詳細 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
		
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「提出する」ボタンを押下しレポート登録画面に遷移")
	void test04() {
		//下部にスクロール
		WebElement root = webDriver.findElement(By.tagName("body"));
		scrollTo(String.valueOf(root.getSize().getHeight()));
		//提出するボタンをクリック
		WebElement submitElement = webDriver.findElement(By.cssSelector("input[value$='を提出する']"));
		submitElement.click();
		pageLoadTimeout(10);
		//タイトルの確認
		assertEquals("レポート登録 | LMS",webDriver.getTitle());
		//エビデンス撮影
		getEvidence(new Object(){});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 報告内容を入力して「提出する」ボタンを押下し確認ボタン名が更新される")
	void test05() {
		//報告内容の入力
		WebElement reportElement = webDriver.findElement(By.cssSelector("textarea[class='form-control']"));
		reportElement.clear(); // 初期値をクリア
		reportElement.sendKeys("難しかったです。");
		//提出するボタンをクリック
		WebElement submitElement = webDriver.findElement(By.cssSelector("button[class='btn btn-primary']"));
		submitElement.click();
		pageLoadTimeout(10);
		//確認ボタン名が更新されているか
		WebElement checkElement = webDriver.findElement(By.cssSelector("input[value$='を確認する']"));
		assertEquals("提出済み日報【デモ】を確認する",checkElement.getAttribute("value"));
		
		//エビデンス撮影
		getEvidence(new Object(){});
	}

}
