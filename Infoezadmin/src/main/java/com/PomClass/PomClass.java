package com.PomClass;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.BaseClass;

public class PomClass extends BaseClass {
	public PomClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[text()='Infoez'][1]")
	public WebElement DashboardTitle;
	
	@FindBy(xpath="//button[text()='Sign in'][1]")
	public WebElement SignIn;
	
	
	@FindBy(xpath="//input[@type='email']")
	public WebElement emailfield;
	
	
	@FindBy(xpath="//input[@type='password']")
	public WebElement EnterPassword;
	
	@FindBy(xpath="//button[@type='submit']")
	public WebElement Submit;
	
	@FindBy(xpath="//div[text()='Welcome back!']")
	public WebElement welcomemessage;
	
	@FindBy(xpath="//p[text()='ADMIN']")
	public WebElement Adminpagetitle;
	
	@FindBy(xpath="//button[.//span[text()='Infoez']]")
	public WebElement Adminpagerofile;
	
	@FindBy(xpath="//h1[text()='Control Center']")
	public WebElement Adminpageheader;
	
	
	@FindBy(xpath="//a[text()='Overview']")
	public WebElement overview;
	
	@FindBy(xpath="//h1[@class='mt-2 font-display text-3xl sm:text-4xl font-bold tracking-tight']")
	public WebElement overviewpagetile;
	
	
	@FindBy(xpath="//a[text()='Add your business'][1]")
	public WebElement Addyourbuisness;
	

	@FindBy(xpath="//*[contains(text(),'Admin submissions are automatically approved')]")
	public WebElement adminApprovalNote;

	@FindBy(xpath="//p[@class='mt-1 text-xs text-error']")
	public WebElement businessErrorMessage;

	
	@FindBy(xpath="//input[@type='file'][@accept='image/png,image/jpeg']")
	public WebElement businessPhotoUpload;
	
	@FindBy(xpath="//div[contains(text(),'Sample business photo attached.')]")
	public WebElement uploadedPhotoPreview;

	
	@FindBy(xpath="//div[@class='flex-1 text-xs']")
	public WebElement toastmessage;
	
	@FindBy(xpath="//a[text()='View pricing'][1]")
	public WebElement chooseprice;
	
	@FindBy(xpath="//h1[text()='Choose your plan']")
	public WebElement subscriptionpagetitle;
	
	@FindBy(xpath="(//button[@type='button'])[2]")
	public WebElement chooseplan;
	
	@FindBy(xpath="//span[text()='Active plan']")
	public WebElement Activeplan;
	
	
	@FindBy(xpath="(//button[@type='button'])[4]")
	public WebElement chooseplanpro;
	
	@FindBy(xpath="(//button[@type='button'])[5]")
	public WebElement chooseplanenter;
	
	@FindBy(xpath="(//button[@type='button'])[3]")
	public WebElement chooseplanstart;
	
	@FindBy(xpath="//a[text()='Pending']")
	public WebElement pending;
	
	@FindBy(xpath="//h1[text()='Pending listings']")
	public WebElement pendingpagetitle;
	
	@FindBy(xpath="//a[text()='Users']")
	public WebElement users;

	@FindBy(xpath="//h1[text()='Users']")
	public WebElement userspagetilt;
	
	@FindBy(xpath="//a[text()='Businesses']")
	public WebElement buisness;
	
	
	@FindBy(xpath="//a[text()='Claims']")
	public WebElement claims;
	
	
	@FindBy(xpath="//h1[@class='font-display text-3xl font-bold tracking-tight']")
	public WebElement claimsheader;
	
	@FindBy(xpath="//a[@class='flex items-center gap-2.5 px-3 py-2 rounded-lg text-xs font-semibold transition-all bg-[#C2570C] text-white shadow-xs']")
	public WebElement claimst;
	
	@FindBy(xpath="(//button[text()='Approve'])[1]")
	public WebElement approve;
	
	@FindBy(xpath="//div[text()='Approved']")
	public WebElement changestatus;

	@FindBy(xpath="(//button[text()='Reject'])[1]")
	public WebElement Reject;
	
	@FindBy(xpath="//span[text()='Rejected']")
	public WebElement rejectchangestatus;
	
	@FindBy(xpath="//a[text()='Categories']")
	public WebElement categories;
	
	@FindBy(xpath="//h1[@class='font-display text-3xl font-bold tracking-tight']")
	public WebElement categoriesheader;
	
	@FindBy(xpath="//input[@placeholder='New category name']")
	public WebElement searchbox;

	@FindBy(xpath="//button[text()='Add']")
	public WebElement addbutton;
	
	@FindBy(xpath="//div[contains(text(),'Category \"health\" added!')]")
	public WebElement addtoastmessage;
	
	
	@FindBy(xpath="(//button[contains(@class,'inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-md ')])[3]")
	public WebElement deletebutton;
	
	@FindBy(xpath="//div[contains(text(),'Category \"Delete Cafes & Bakeries\" deleted.')]")
	public WebElement deletetoastmessage;
	
	@FindBy(xpath="//span[@class='text-sm font-semibold text-black']")
	public WebElement Adminrprofile;
	
	
	@FindBy(xpath="//div[text()='Profile']")
	public WebElement profile;
	
	@FindBy(xpath="//div[text()='Favorites']")
	public WebElement  favourites;

	@FindBy(xpath="//div[text()='My Reviews']")
	public WebElement Myreviews;
	
	@FindBy(xpath="//div[text()='My Enquiries']")
	public WebElement Myenquries;
	
	
	@FindBy(xpath="//div[text()='Notifications']")
	public WebElement Notification;
	
	@FindBy(xpath="//div[text()='Subscription']")
	public WebElement subscription;
	
	@FindBy(xpath="//div[text()='Business Dashboard']")
	public WebElement Buisnessdashboard;
	
	@FindBy(xpath="//div[@role='menuitem'][8]")
	public WebElement Admin;

	@FindBy(xpath="//div[@class='border-b border-explore bg-grey-light/50 px-4 py-3']")
	public WebElement Adminprofiletitle;
	
	@FindBy(xpath="//h1[text()='Your profile']")
	public WebElement profiletitle;
	
	@FindBy(xpath="//h1[text()='Your favorites']")
	public WebElement favouritepagetitle;
	
	@FindBy(xpath="//h1[text()='Your reviews']")
	public WebElement reviewspagetitle;
	
	@FindBy(xpath="//h1[text()='Your enquiries']")
	public WebElement enquriespagetitle;
	
	@FindBy(xpath="//h1[text()='Notifications']")
	public WebElement Notificationpagetitle;

	
	@FindBy(xpath="//h1[text()='Notifications']")
	public WebElement Notificationtitle;
	
	@FindBy(xpath="//h1[text()='Business dashboard']")
	public WebElement buisnesspagetitle;
	
	@FindBy(xpath="//a[text()='Add Business']")
	public WebElement Addbusiness;
	
	@FindBy(xpath="//div[@class='space-y-6']")
	public WebElement Businessdashboardtitle;
	

	@FindBy(xpath="//div[text()='Log out']")
	public WebElement logout;
	
	@FindBy(xpath="//button[@aria-label='Dismiss notification']")
	public WebElement Closebutton;
	
	
	@FindBy(xpath="//a[text()='Explore']")
	public WebElement Explore ;
	
	@FindBy(xpath="//h1[@class='text-3xl font-extrabold tracking-tight text-black sm:text-4xl']")
	public WebElement Businessneader ;
	
	@FindBy(xpath="//a[text()='Near me']")
	public WebElement Nearme ;
	
	
	@FindBy(xpath="//h1[@class='mt-2 font-display text-3xl sm:text-4xl font-bold tracking-tight']")
	public WebElement mapviewheader ;
	
	@FindBy(xpath="//a[text()='How it works'][1]")
	public WebElement Howitworks ;
	
	@FindBy(xpath="//h1[text()='How Infoez works']")
	public WebElement Howitworkspageheader ;
	
	@FindBy(xpath="//a[text()='Pricing'][1]")
	public WebElement pricing ;
	
	@FindBy(xpath="(//button[@role='combobox'])[1]")
	public WebElement dropdown ;

	@FindBy(xpath="//*[text()='business_owner'][1]")
	public WebElement dropdownname ;
	
	@FindBy(xpath="//div[contains(text(),'Role updated')]")
	public WebElement Roleupdatedtoastmessage ;
	
	@FindBy(xpath="(//button[contains(@class,'nline-flex items-center justify-center gap-2 whitespace-nowrap')])[2]") 
	public WebElement deletepopup ;
	
	@FindBy(xpath="//div[contains(text(),'Deleted')]") 
	public WebElement deletesuccesspopup ;
	
	
	@FindBy(xpath="(//button[contains(text(),'Feature')])[1]")
	public WebElement Featuredbutton ;
	
	@FindBy(xpath="(//div[contains(text(),'Featured')])[1]")
	public WebElement Featuredtext ;
	
	
	@FindBy(xpath="//div[contains(text(),'Featured toggled')]")
	public WebElement featuretogglemesssage ;
	
	
	@FindBy(xpath="(//button[contains(text(),'Unfeature')])[1]")
	public WebElement unfeaturedbutton;
	
	
	@FindBy(xpath="(//div[contains(text(),'Unfeature')])[1]")
	public WebElement unfeaturedtext;
	
	@FindBy(xpath="(//button[contains(@class,'inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-md text-sm font-medium transition-colors')])[2]")
	public WebElement featuredeletepopup;
		
	@FindBy(xpath="//div[@class='rounded-xl border border-border bg-card p-4 flex items-center justify-between']")
	public List <WebElement> categorylist;
	
	@FindBy(xpath="//h1[@class='mt-2 font-display font-bold text-3xl sm:text-4xl tracking-tight']")
	public WebElement Exploreheader;
	
	@FindBy(xpath="//button[@class='flex items-center gap-2 rounded-full pl-1 pr-3 py-1 hover:bg-muted transition-colors']")
	public WebElement Adminprofilemenu;
	
	@FindBy(xpath="//div[@class='px-2 py-1.5 text-sm font-normal']")
	public WebElement Adminprofilemenuheader;
	
	
	@FindBy(xpath="//button[text()='Mark read'][1]")
	public WebElement markread ;
	
	
	@FindBy(xpath="//button[text()='Mark all read']")
	public WebElement markallread;
	
	@FindBy(xpath="//button[text()='Approve'][1]")
	public WebElement approved;
	
	@FindBy(xpath="//button[text()='Reject'][1]")
	public WebElement Rejected;
	
	@FindBy(xpath="//div[text()='Listing approved']")
	public WebElement  approvedmessage;
	
	@FindBy(xpath="//div[text()='Listing rejected']")
	public WebElement rejectedmessage;
	
	
	@FindBy(xpath="// textarea[contains(@class,'flex min-h-[60px] w-full rounded-md border border-input bg-transparent px-3')]")
	public WebElement pendingtextarea;
	
	@FindBy(xpath="//button[text()='Reject listing']")
	public WebElement Rejectelisting;
	
	@FindBy(xpath="//button[text()='Cancel']")
	public WebElement  cancel;
	
	@FindBy(xpath="//h2[text()='Reject listing']")
	public WebElement  rejectpopupheader;
	
	@FindBy(xpath="(//input[contains(@class,'flex h-9 w-full rounded-md border border-input bg-transparent px-3 py-1 text-base')])[3]")
	public WebElement Profilename;
	
	@FindBy(xpath="(//input[contains(@class,'flex h-9 w-full rounded-md border border-input bg-transparent px-3 py-1 text-base')])[4]")
	public WebElement profilephone;
	
	@FindBy(xpath="(//input[contains(@class,'flex h-9 w-full rounded-md border border-input bg-transparent px-3 py-1 text-base')])[5]")
	public WebElement Avatarurl;
	
	@FindBy(xpath="//button[text()='Save changes']")
	public WebElement  savechanges;
	
	@FindBy(xpath="//div[text()='Profile updated']")
	public WebElement savechangesupdated;
	
	@FindBy(xpath="//a[text()='All Businesses']")
	public  WebElement  Allbusiness;
	
	@FindBy(xpath="//a[text()='Featured']")
	public  WebElement  Featured;
	
	@FindBy(xpath="//a[text()='Top Rated']")
	public  WebElement  TopRated;
	
	
	@FindBy(xpath="//a[text()='Add your business']")
	public  WebElement  Addyourbusiness;
				
	@FindBy(xpath="//a[text()='Pricing plans']")
	public  WebElement Pricingplans;
	
	@FindBy(xpath="(//a[text()='How it works'])[2]")
	public  WebElement Howclaimswork;
	
	@FindBy(xpath="(//a[text()='Pricing'])[2]")
	public   WebElement Pricing;

	@FindBy(xpath="//a[text()='Contact']")
	public WebElement Contact;
	
	@FindBy(xpath = "//h1[@class='mt-2 font-display font-bold text-3xl sm:text-4xl tracking-tight']")
	public WebElement businessheading;
	
	@FindBy(xpath = "//div[@class='mt-8 grid grid-cols-2 md:grid-cols-3 gap-4']")
	public WebElement overviewcard;
	//div[@class='mt-8 grid grid-cols-2 md:grid-cols-3 gap-4']
	
}

