package com.StepDefinition;

import java.io.File;

import org.openqa.selenium.Alert;

import com.BaseClass.BaseClass;
import com.PomClass.PomClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class StepDefinition extends BaseClass{
	PomClass R=new PomClass(driver);
	@Given("user is on infoez dashboadpage")
	public void user_is_on_infoez_dashboadpage() {
		Assert.assertTrue(isDisplayed(R.DashboardTitle));
		 System.out.println("User is navigated to dashboard page successfully:"+getText(R.DashboardTitle));
	}

	@When("user clicks Signin on the top cornor")
	public void user_clicks_signin_on_the_top_cornor() {
	    click(R.SignIn);
	}

	@When("user  enters Email id in the Emailfield    {string}")
	public void user_enters_email_id_in_the_emailfield(String Emailid) {
		 clearText(R.emailfield);
		 Assert.assertTrue(isDisplayed(R.emailfield));
		 sendKeys(R.emailfield, Emailid);
	}

	@When("user enters  password in the passwordfield {string}")
	public void user_enters_password_in_the_passwordfield(String password) {
		clearText(R.EnterPassword);
		 Assert.assertTrue(isDisplayed(R.EnterPassword));
		 sendKeys(R.EnterPassword, password);
	}

	@When("user clicks signin button")
	public void user_clicks_signin_button() {
	    click(R.Submit);
	}

	@Then("User should be navigated to the Adminpage {string}")
	public void user_should_be_navigated_to_the_adminpage(String result) {
		switch (result) {
		case "valid":
			waitForVisibility(R.welcomemessage);
			 Assert.assertTrue(isDisplayed(R.welcomemessage));
			 System.out.println("User is navigated to home page successfully:"+getText(R.welcomemessage));
	}

	}
	@When("user wait for invisibility of welcome message")
	public void user_wait_for_invisibility_of_welcome_message() {
		waitForInvisibility(R.welcomemessage);
	}
	
	@When("user clicks home page profile menu")
	public void user_clicks_home_page_profile_menu() {	
		waitforvisibility(R.Adminprofilemenu);
    	movetoelements(R.Adminprofilemenu);   
	}

	@Given("user  is on admin dashboardpage")
	public void user_is_on_admin_dashboardpage() {
		waitforvisibility(R.Adminpagerofile);
		 Assert.assertTrue(getCurrentURL().contains("admin"));
		 Assert.assertTrue(isDisplayed(R.Adminpagerofile));
		 System.out.println("User is navigated to home page successfully:"+getText(R.Adminpagerofile));
	}
	

	@When("user clicks overview on the side navigation menu")
	public void user_clicks_overview_on_the_side_navigation_menu() {
		waitforvisibility(R.overview);
	   click(R.overview);
	}

	@When("user verifies overview page is loaded correctly")
	public void user_verifies_overview_page_is_loaded_correctly() {
		Assert.assertTrue(isDisplayed(R.overviewpagetile));
		 System.out.println("User is on overview page successfully:"+getText(R.overviewpagetile));
	}

	@When("user clicks Addyour buisness in overview")
	public void user_clicks_addyour_buisness_in_overview() {
	
	    click(R.Addbusiness);
	}

	@When("user clicks validates add your buisness page is loaded successfully")
	public void user_clicks_validates_add_your_buisness_page_is_loaded_successfully() {
		 Assert.assertTrue(getCurrentURL().contains("/business/new"));
		 Assert.assertTrue(isDisplayed(R.Addyourbuisness));
		 System.out.println("User is on add your buisness page successfully:"+getText(R.Addyourbuisness));
	}
	
	@Given("user clicks Choose price button")
	public void user_clicks_choose_price_button() {
		scrollToElement(R.chooseprice);
	    click(R.chooseprice);
	}

	@When("user navigates to merchant subscription page")
	public void user_navigates_to_merchant_subscription_page() {
		Assert.assertTrue(getCurrentURL().contains("/pricing"));
		 Assert.assertTrue(isDisplayed(R.subscriptionpagetitle));
		 System.out.println("User is on subscription page successfully:"+getText(R.subscriptionpagetitle));
	}

	

	@When("User clicks pending on the side navigation menu")
	public void user_clicks_pending_on_the_side_navigation_menu() {
	   click(R.pending);
	}

	@When("user validates pending page opened")
	public void user_validates_pending_page_opened() {
		Assert.assertTrue(getCurrentURL().contains("/admin/pending"));
		 Assert.assertTrue(isDisplayed(R.pendingpagetitle));
		 System.out.println("User is on pending page successfully:"+getText(R.pendingpagetitle));
	}

	@When("user clicks users on the side navigation menu")
	public void user_clicks_users_on_the_side_navigation_menu() {
	    click(R.users);
	}

	@When("user validates users page opened")
	public void user_validates_users_page_opened() {
		Assert.assertTrue(getCurrentURL().contains("/admin/users"));
		 Assert.assertTrue(isDisplayed(R.userspagetilt));
		 System.out.println("User is on user page successfully:"+getText(R.userspagetilt));
	}

	@When("users clicks Businesses on the side navigation menu")
	public void users_clicks_businesses_on_the_side_navigation_menu() {
	    click(R.buisness);
	}

	@When("user validates Businesses page opened")
	public void user_validates_businesses_page_opened() {
		Assert.assertTrue(getCurrentURL().contains("/admin/businesses"));
		 Assert.assertTrue(isDisplayed(R.buisness));
		 System.out.println("User is on business page successfully:"+getText(R.buisness));
	}

	@When("users clicks claims on the side navigation menu")
	public void users_clicks_claims_on_the_side_navigation_menu() {
	   click(R.claims);
	}

	@When("user validates claims page opened")
	public void user_validates_claims_page_opened() {
		Assert.assertTrue(getCurrentURL().contains("/admin/claims"));
		 Assert.assertTrue(isDisplayed(R.claimsheader));
		 System.out.println("User is on claims page successfully:"+getText(R.claimsheader));
	}

	@When("users clicks approve on claims page")
    public void users_clicks_approve_on_claims_page() {
       click(R.approve);
        
    }

    @Then("user validates approve as changed to approved")
    public void user_validates_approve_as_changed_to_approved() {
    	 String actualStatus=getText(R.changestatus);
         String ExpectedStatus="Approved"	; 
        Assert.assertEquals( actualStatus,ExpectedStatus);
        System.out.println("PASS: Claim status changed to Approved:"+actualStatus);
    }

    @When("user clicks Reject on claims page")
    public void user_clicks_reject_on_claims_page() { 	
    		click(R.Reject);	 
     }
        
    @Then("user validates Reject as changed to rejected")
    public void user_validates_reject_as_changed_to_rejected() {
    	String actualStatus=getText(R.rejectchangestatus);
        String ExpectedStatus="Rejected"	; 
       Assert.assertEquals( actualStatus,ExpectedStatus);
       System.out.println("PASS: Claim status changed to Rejected:"+actualStatus);
    }
    
    @When("users clicks categories on the side navigation menu")
    public void users_clicks_categories_on_the_side_navigation_menu() {
       click(R.categories);
    }

    @When("user  validates categories page is opened")
    public void user_validates_categories_page_is_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/admin/categories"));
		 Assert.assertTrue(isDisplayed(R.categoriesheader));
		 System.out.println("User is on categories page successfully:"+getText(R.categories));
    }

   
    @When("user enters new cagtegory in searchbox {string}")
    public void user_enters_new_cagtegory_in_searchbox(String Newcategory) {
    	sendKeys(R.searchbox, Newcategory);
    }

    @When("users clicks the add button")
    public void users_clicks_the_add_button() {
        click(R.addbutton);
    }

    @Then("user validates new category added toast message appear")
    public void user_validates_new_category_added_toast_message_appear() {
    	int beforecount=R.categorylist.size();
    	 System.out.println("Before count:"+beforecount);
    	 click(R.addbutton);
    	 int aftercount=R.categorylist.size();
    	 System.out.println("After count:"+aftercount);
    	 if(aftercount == beforecount +1) {
    		 System.out.println("category added successfully");
    	 }
    	 else
    	 {
    		 System.out.println("category is not added  ");
    	 }
    }
    	 
    @Then("user clicks delete icon in one category")
    public void user_clicks_delete_icon_in_one_category() {
        click(R.deletebutton);
    }

    @Then("user validates deleted cagtegory toast message appear")
    public void user_validates_deleted_cagtegory_toast_message_appear() {
          acceptAlert();
    }
    @When("user clicks Admin profile menu")
    public void user_clicks_admin_profile_menu() throws InterruptedException {
    	Thread.sleep(10000);
    	waitforvisibility(R.Adminprofilemenu);
    	movetoelements(R.Adminprofilemenu);
       
    }
    @When("user verifies admin profile menu opened")
    public void user_verifies_admin_profile_menu_opened() {
		 Assert.assertTrue(isDisplayed(R.Adminprofilemenuheader));
		 System.out.println("User is on  adminprofile page successfully:"+getText(R.Adminprofilemenuheader));
    }
    @When("user clicks Profile on menu")
    public void user_clicks_profile_on_menu() {
        click(R.profile);
    }
    @Then("user validates Profile page opened")
    public void user_validates_profile_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/profile"));
		 Assert.assertTrue(isDisplayed(R.profiletitle));
		 System.out.println("User is on profilepage page successfully:"+getText(R.profiletitle));
    }
    @When("user clicks profile menu")
    public void user_clicks_profile_menu() {
    	waitforvisibility(R.Adminprofilemenu);
    	movetoelements(R.Adminprofilemenu);
    	
    }

    @When("user clicks Favorites on profile")
    public void user_clicks_favorites_on_profile() {
        click(R.favourites);
    }
    @Then("user validates Favorites page opened")
    public void user_validates_favorites_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/favorites"));
		 Assert.assertTrue(isDisplayed(R.favouritepagetitle));
		 System.out.println("User is on favourite page successfully:"+getText(R.favouritepagetitle));
    }



    @When("user clicks My Reviews on profile")
    public void user_clicks_my_reviews_on_profile() throws InterruptedException {
    	Thread.sleep(30000);
       click(R.Myreviews);
    }

    @Then("user validates My Reviews page opened")
    public void user_validates_my_reviews_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/my-reviews"));
		 Assert.assertTrue(isDisplayed(R.reviewspagetitle));
		 System.out.println("User is on myreviews page title successfully:"+getText(R.reviewspagetitle));
    }

    @When("user clicks My Enquiries on profile")
    public void user_clicks_my_enquiries_on_profile() {
        click(R.Myenquries);
    }

    @Then("user validates My Enquiries page opened")
    public void user_validates_my_enquiries_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/my-enquiries"));
		 Assert.assertTrue(isDisplayed(R.enquriespagetitle));
		 System.out.println("User is on Myenquries page title successfully:"+getText(R.enquriespagetitle));
    }

    @When("user clicks Notifications on profile")
    public void user_clicks_notifications_on_profile() {
       click(R.Notification);
    }

    @Then("user validates Notifications page opened")
    public void user_validates_notifications_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/notification"));
		 Assert.assertTrue(isDisplayed(R.Notificationtitle));
		 System.out.println("User is on Notification page title successfully:"+getText(R.Notificationtitle));
    }

    @When("user clicks Business Dashboard on profile")
    public void user_clicks_business_dashboard_on_profile() {
        click(R.Buisnessdashboard);
    }

    @Then("user validates Business Dashboard page opened")
    public void user_validates_business_dashboard_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/business/dashboard"));
		 Assert.assertTrue(isDisplayed(R.buisnesspagetitle));
		 System.out.println("User is on Business page title successfully:"+getText(R.buisnesspagetitle));
    }

    @When("user clicks Admin on profile")
    public void user_clicks_admin_on_profile() {
    	waitforvisibility(R.Admin);
        movetoelements(R.Admin);
    }

    @Then("user validates Admin page opened")
    public void user_validates_admin_page_opened() {
    	Assert.assertTrue(getCurrentURL().contains("admin"));
		 Assert.assertTrue(isDisplayed(R.Adminpageheader));
		 System.out.println("User is navigated to home page successfully:"+getText(R.Adminpageheader));
    
    }
    
   

    @When("user clicks Log out on profile")
    public void user_clicks_log_out_on_profile() throws InterruptedException {
         scrollToElement(R.logout);
    }

    @Then("user validates Login page opened")
    public void user_validates_login_page_opened() {
    	Assert.assertTrue(isDisplayed(R.DashboardTitle));
		 System.out.println("User is navigated to dashboard page successfully:"+getText(R.DashboardTitle));
    }

    @When("user clicks Subscription on profile")
    public void user_clicks_subscription_on_profile() {
        click(R.subscription);
    }
    @When("user clicks Explore button on top menu")
    public void user_clicks_explore_button_on_top_menu() {
        click(R.Explore);
    }

    @Then("users validates Explore page  is opened")
    public void users_validates_explore_page_is_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/search"));
		 Assert.assertTrue(isDisplayed(R.Exploreheader));
		 System.out.println("User is on consumer explorepage successfully:"+getText(R.Exploreheader));
    }

    @Then("user clicks Nearme button on top menu")
    public void user_clicks_nearme_button_on_top_menu() {
        click(R.Nearme);
    }

    @Then("users validates Nearme map view page  is opened")
    public void users_validates_nearme_map_view_page_is_opened() {
    	Assert.assertTrue(getCurrentURL().contains("/map"));
		 Assert.assertTrue(isDisplayed(R.mapviewheader));
		 System.out.println("User is on consumer nearme page successfully:"+getText(R.mapviewheader));
    }

    @Then("user clicks Howitworks button on top menu")
    public void user_clicks_howitworks_button_on_top_menu() {
        click(R.Howitworks);
    }

    @Then("user validates Howitworks page details")
    public void user_validates_howitworks_page_details() {
    	Assert.assertTrue(getCurrentURL().contains("/how-it-works"));
		 Assert.assertTrue(isDisplayed(R.Howitworkspageheader));
		 System.out.println("User is on consumer how it works page successfully:"+getText(R.Howitworkspageheader));
    }

    @Then("user clicks pricing button on top menu")
    public void user_clicks_pricing_button_on_top_menu() {
       click(R.pricing);
    }

    
    @Given("user clicks Role from dropdwon")
    public void user_clicks_Role_from_dropdwon() {
       try {
    	   click(R.dropdown);
    	   System.out.println("User role selected   successfully:"+getText(R.dropdownname));
       }
       catch(Exception e)
       {
    	   System.out.println("User role is not selected   successfully:"+getText(R.dropdownname)); 
       
       throw e;
       }
    }


    @When("user validates role  has updated successfully")
    public void user_validates_role_has_updated_successfully() {
       String actual = getText(R.Roleupdatedtoastmessage).trim();
       Assert.assertTrue("Role updated toast message is not displayed",actual.contains("Role updated"));
       System.out.println("Toastmessage:"+actual);
    }
    
    @When("user deletes one user from list")
    public void user_deletes_one_user_from_list() {
    	waitForVisibility(R.deletepopup);
         movetoelements(R.deletepopup);
    }

    @When("user cancel the delete popmenu")
    public void user_cancel_the_delete_popmenu() {
    	click(R.deletepopup);
    	dismissAlert();
    	 Assert.assertTrue(isDisplayed(R.userspagetilt));
		 System.out.println("User deleted cancelled  successfully:"+getText(R.userspagetilt));
    }

    @When("user confirm the delete option from popup")
    public void user_confirm_the_delete_option_from_popup() {
      acceptAlert();
      Assert.assertTrue(isDisplayed(R.deletesuccesspopup));
		 System.out.println("User deleted successfully:"+getText(R.deletesuccesspopup));
      
    }
    @Given("user clicks featured in businesses")
    public void user_clicks_featured_in_businesses() {
        click(R.Featuredbutton);
    }

    @Then("user  validates the businesses as featured")
    public void user_validates_the_businesses_as_featured() {
    	waitforvisibility(R.Featuredtext);
    	String actual =getText(R.Featuredtext).trim();
    	 System.out.println("Business featured  successfully:"+actual);
    	String Expected = "Featured";
    	  Assert.assertEquals(Expected,actual);
    }

    @Then("user clicks unfeatured in businesses")
    public void user_clicks_unfeatured_in_businesses() {
       click(R.unfeaturedbutton);
    }

    @Then("user  validates the businesses as unfeatured")
    public void user_validates_the_businesses_as_unfeatured() {
    	 Assert.assertTrue(isDisplayed(R.Featuredbutton));
		 System.out.println("feature button  successfully:"+getText(R.Featuredbutton));
    }

    @Then("user deletes one business from list")
    public void user_deletes_one_business_from_list() {
    	waitForVisibility(R.featuredeletepopup);
        movetoelements(R.featuredeletepopup);
    }


    @Given("user cancel the delete popmenu businesss")
    public void user_cancel_the_delete_popmenu_businesss() {
    	switchalert();
    }

    @Given("user confirm the delete option from popup  businesss")
    public void user_confirm_the_delete_option_from_popup_businesss() {
        acceptAlert();
    }

    @When("user navigates to  subscription page")
    public void user_navigates_to_subscription_page() {
    	  Assert.assertTrue(getCurrentURL().contains("/subscription"));
    		 Assert.assertTrue(isDisplayed(R.subscriptionpagetitle));
    		 System.out.println("User is on subscription page successfully:"+getText(R.subscriptionpagetitle));
    }


    @Then("user clicks notification Mark as read button")
    public void user_clicks_notification_mark_as_read_button() {
       click(R.markread);
    }

    @Then("user clicks notification mark all as read")
    public void user_clicks_notification_mark_all_as_read() {
       click(R.markallread);
    }
    @When("user clicks  approve businesses request")
    public void user_clicks_approve_businesses_request() {
       click(R.approved);
    }

    @When("user validates pending request has approved message appeared")
    public void user_validates_pending_request_has_approved_message_appeared() {
    	Assert.assertTrue(isDisplayed(R.approvedmessage));
		 System.out.println("pending Request has Approved:"+getText(R.approvedmessage));
    }

    @When("user clicks Reject businesses request")
    public void user_clicks_reject_businesses_request() {
    	waitforvisibility(R.Rejected);
        click(R.Rejected);
    }

    @When("user validates Reject popup window opened")
    public void user_validates_reject_popup_window_opened() {
    	Assert.assertTrue(isDisplayed(R.rejectpopupheader));
		 System.out.println("Reject Popup window has opened :"+getText(R.rejectpopupheader));
    }

    @When("user clicks cancel reject popup")
    public void user_clicks_cancel_reject_popup() {
       click(R.cancel);
    }

       
       
       @When("user Enter Reason for reject request {string}")
       public void user_enter_reason_for_reject_request(String Reason) {
    	   clear(R.pendingtextarea);
    	   sendKeys(R.pendingtextarea, Reason);
       }



    @When("user clicks the reject button in popup")
    public void user_clicks_the_reject_button_in_popup() {
       click(R.Rejectelisting);
    }

    @Then("user validates Reject buisnesses reject message has appeared")
    public void user_validates_reject_buisnesses_reject_message_has_appeared() {
    	Assert.assertTrue(isDisplayed(R.rejectedmessage));
		 System.out.println("pending Request has Rejected:"+getText(R.rejectedmessage));
    }

    @Given("user Enters  Name in profileNamefield {string}")
    public void user_enters_name_in_profile_namefield(String Name) {
        clear(R.Profilename);
        sendKeys(R.Profilename, Name);
    }

    @When("user Enters the PhoneNumber in PhoneNumberfield  {string}")
    public void user_enters_the_phone_number_in_phone_numberfield(String Phone) {
    	 clear(R.profilephone);
         sendKeys(R.profilephone, Phone);
        
    }

    @When("user Enters the Avatar URL  {string}")
    public void user_enters_the_avatar_url(String AvatarURL) {
    	clear(R.Avatarurl);
        sendKeys(R.Avatarurl, AvatarURL);
    }

    @Then("user validate the profile details updated successfully {string}")
    public void user_validate_the_profile_details_updated_successfully(String status) {
    	click(R.savechanges);
    	switch (status) {
		case "valid":
			waitForVisibility(R.savechangesupdated);
			 Assert.assertTrue(isDisplayed(R.savechangesupdated));
			 System.out.println("profile updated successfully:"+getText(R.savechangesupdated));
	}

    }

    @Given("user clicks All Businesses in bottom")
    public void user_clicks_all_businesses_in_bottom() {
       waitforvisibility(R.Allbusiness);
       movetoelements(R.Allbusiness);
    }

    @Then("user validates  All Businesses page opened")
    public void user_validates_all_businesses_page_opened() {
    	waitforvisibility(R.businessheading);
    	Assert.assertTrue(isDisplayed(R.businessheading));
		 System.out.println("Footer page opened successfully:"+getText(R.businessheading));
    }

    @When("user clicks featured in bottom")
    public void user_clicks_featured_in_bottom() {
    	waitforvisibility(R.Featured);
	       movetoelements(R.Featured);
    }

    @Then("user validates  featured page opened")
    public void user_validates_featured_page_opened() {
    	Assert.assertTrue(isDisplayed(R.businessheading));
		 System.out.println("Footer page opened successfully:"+getText(R.businessheading));
    }

    @When("user clicks toprated in bottom")
    public void user_clicks_toprated_in_bottom() {
    	waitforvisibility(R.TopRated);
	       movetoelements(R.TopRated);
    }

    @Then("user validates  toprated page opened")
    public void user_validates_toprated_page_opened() {
    	Assert.assertTrue(isDisplayed(R.businessheading));
		 System.out.println("Footer page opened successfully:"+getText(R.businessheading));
    }

    @When("user clicks  add your businesses")
    public void user_clicks_add_your_businesses() {
        
    waitforvisibility(R.Addyourbusiness);
       movetoelements(R.Addyourbusiness);
    }

    @Then("user clicks pricing plans")
    public void user_clikcs_pricing_plans() {
    	 waitforvisibility(R.Pricingplans);
	       movetoelements(R.Pricingplans);
    }

    @Then("user validates  pricing plans page opened")
    public void user_validates_pricing_plans_page_opened() {
    	Assert.assertTrue(isDisplayed(R.subscriptionpagetitle));
		 System.out.println("Footer page opened successfully:"+getText(R.subscriptionpagetitle));
    }

   

    @Then("user clicks how claims work")
    public void user_clicks_how_claims_work() {
    	 waitforvisibility(R.Howclaimswork);
	       movetoelements(R.Howclaimswork);
        
    }

    @Then("user validates how claims work page opened")
    public void user_validates_how_claims_work_page_opened() {
    	Assert.assertTrue(isDisplayed(R.Howitworkspageheader));
		 System.out.println("Footer page opened successfully:"+getText(R.Howitworkspageheader));
    }

    @Then("user clicks  pricing in bottom")
    public void user_clicks_pricing_in_bottom() {
    	waitforvisibility(R.Pricing);
	       movetoelements(R.Pricing);
    }

    @Then("user validates  pricing in bottom page opened")
    public void user_validates_pricing_in_bottom_page_opened() {
    	Assert.assertTrue(isDisplayed(R.subscriptionpagetitle));
		 System.out.println("Footer page opened successfully:"+getText(R.subscriptionpagetitle));
    }

    @Then("user clicks Contact in bottom")
    public void user_clicks_contact_in_bottom() {
    	waitforvisibility(R.Contact);
	       movetoelements(R.Contact);
    }

    @Then("user verifies overview summary cards displayed")
    public void user_verifies_overview_summary_cards_displayed() {
    	Assert.assertTrue(isDisplayed(R.overviewcard));
		 System.out.println("Footer page opened successfully:"+getText(R.overviewcard));
    }



}


	
