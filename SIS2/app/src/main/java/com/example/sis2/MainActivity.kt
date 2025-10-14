package com.example.sis2

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    lateinit var recyclerView: RecyclerView

    lateinit var layoutManager: LinearLayoutManager


    override fun onSaveInstanceState(outState: Bundle){
        super.onSaveInstanceState(outState)

        val firstVisible = layoutManager.findFirstVisibleItemPosition()
        outState.putInt("scroll_position", firstVisible)

        //outState.putParcelableArrayList("posts", ArrayList(list))
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        val position = savedInstanceState.getInt("scroll_position", 0)
        recyclerView.scrollToPosition(position)
        //list = savedInstanceState.getParcelableArrayList<Post>("posts") ?.toMutableList() ?: createPosts()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titleIV = findViewById<ImageView>(R.id.logoImageView)
        Glide.with(this).load(Constants.VOGUE_TITLE).into(titleIV)

        //list = createPosts()

//        list = savedInstanceState
//            ?.getParcelableArrayList<Post>("posts")
//            ?.toMutableList()
//            ?: createPosts()

        recyclerView = findViewById(R.id.recyclerView)
        layoutManager = LinearLayoutManager(this)
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = Adapter(Constants.POSTS_LIST)

        savedInstanceState?.let {
            val position = it.getInt("scroll_position", 0)
            recyclerView.scrollToPosition(position)
        }

    }

//    fun createPosts(): MutableList<Post>{
//        return mutableListOf(
//            Post("https://assets.vogue.com/photos/68d17139db2c953463a1c423/4:3/w_960,c_limit/2236128181","Celebrity Style","Dua Lipa Makes the Bullet Bra Work in the Real World","By Hannah Jackson", true),
//            Post("https://assets.vogue.com/photos/68d0102ea226facb3a9f1121/4:3/w_960,c_limit/RG11JH-P01_FA25_NikeSKIMS_KK_LOOKBOOK_NS_LOOK_02_MATTE+AKS+IN_OBSIDIAN_0087_v4_FINAL_0917_FINALS-1.jpg","Celebrity Style","Kim Kardashian Introduces NikeSkims—And Shares Her Go-To Exercise, Workout Playlist, and Gym Essentials","By Christian Allaire"),
//            Post("https://assets.vogue.com/photos/68d0092e5bf2b341fcfa19a3/4:3/w_960,c_limit/GettyImages-2235479972.jpg","Celebrity Style","The Best Dressed Stars of the Week Nailed Both Casual and Formal Style","By Christian Allaire"),
//            Post("https://assets.vogue.com/photos/68cff479792c3d348a3f2cf6/4:3/w_960,c_limit/2235971415","Celebrity Style","It’s Officially Fall: Dua Lipa Has Pants On","By Anna Cafolla"),
//            Post("https://assets.vogue.com/photos/68cc303044e21241a87d433d/4:3/w_640,c_limit/20250725_NN_Mapc_Nikon2_0328_1563_v1_SOCIAL_QC.jpg","Magazine","Marc Jacobs and A.P.C.’s Jean Touitou Launch A Capsule Collection","By Olivia Singer"),
//            Post("https://assets.vogue.com/photos/68d1706cdb2c953463a1c421/4:3/w_640,c_limit/VO1025_Govan_01.jpg","Magazine","Inside Michael Govan and Katherine Ross’s Mid-Century Los Angeles Marvel","By Dodie Kazanjian, Photography by Alec Soth"),
//            Post("https://assets.vogue.com/photos/68d25a279f9b034740504204/4:3/w_640,c_limit/2025056187","Arts","Qween Jean on Creating the Costumes—or ‘the Armor’—for Saturday Church","By Juan A. Ramírez"),
//            Post("https://assets.vogue.com/photos/68cd9cd0c0876620b2c8b7f1/4:3/w_640,c_limit/AdobeStock_825423955%20(1)%20copy.jpg","Beauty","Vogue Verified: The Clinique Moisture Surge Is the Tall Drink of Water My 40+ Skin Needs This Fall","By Jenny Berg"),
//            Post("https://assets.vogue.com/photos/68d23671a081530d1bfe2dee/4:3/w_640,c_limit/2212837282","Books","Kamala Harris Is Ready for Her Next Chapter","By Vogue"),
//            Post("https://assets.vogue.com/photos/5f6a4b098c05df237c3ca185/4:3/w_640,c_limit/MCDEMRE_EC002.jpg","Fashion","30 Years After Empire Records, I Still Want to Dress Like the Cast","By Christian Allaire"),
//            Post("https://assets.vogue.com/photos/68d1a885ba99f03bd4a5b02f/4:3/w_640,c_limit/1077381520","Music","Lilith Fair: Building a Mystery Introduces the Iconic Festival to a New Generation","By Laia Garcia-Furtado"),
//            Post("https://assets.vogue.com/photos/68d20809feb8acdfa78a92b4/4:3/w_640,c_limit/MMDSHOW_EC002.jpg","TV & Movies","57 Thoughts I Had While Rewatching Showgirls","By Emma Specter"),
//            Post("https://assets.vogue.com/photos/68cdb784fa09ffcbc3ec6cd8/4:3/w_640,c_limit/scan_kya_george@condenast.com_2025-08-20-11-24-11%20copy%20(2).jpg","Beauty","These Hair Masks Can Revive Dry, Damaged Ends","By Iman Balagam"),
//            Post("https://assets.vogue.com/photos/68d193bfa7001f02c5a02936/4:3/w_640,c_limit/AdobeStock_493364841%20copy.jpg","Wellness","The Latest in Maternal Health Fear Mongering? Tylenol","By Fiorella Valdesolo"),
//            Post("https://assets.vogue.com/photos/68d19586fa22ff504eaf4740/4:3/w_640,c_limit/CHAPPELLROAN_CAROLINEXIA_086%20copy.jpg","Fashion","Chappell Roan Fans Brought Chainmail, Sad Clown Makeup, and Cowboy Hats Galore to Her New York Concert","By Hannah Jackson"),
//            Post("https://assets.vogue.com/photos/68d1ad3ea7acc3e40fa3df2d/4:3/w_640,c_limit/BurberryLFW_SS26_Backstage_Acielle_04.jpg","Runway","Go Backstage at Burberry, Dilara Findikoglu, and More at the Spring 2026 Shows in London","Photography by Acielle/Style Du Monde"),
//            Post("https://assets.vogue.com/photos/68c9f7b00463ee43065ccd62/4:3/w_640,c_limit/fb9cf2f0-a592-11ef-bb50-1f0c63056be5_gallery%20(1)%20copy.jpg","Beauty","Achieve All Your Hair Goals With Vogue’s Top-Ranked Hair Tools","By Kiana Murden and Conçetta Ciarlo"),
//            Post("https://assets.vogue.com/photos/68d1627680a6d19a2f7e0f56/4:3/w_640,c_limit/the%20bull.jpg","Travel","The 5 Best Hotels in the Cotswolds, According to Vogue","By Jo Rodgers"),
//            Post("https://assets.vogue.com/photos/68d0c14b0bfa06b1dea5d129/4:3/w_640,c_limit/LP-1.jpg","Runway","Harness, Meet Potential: Leo Prothmann Delivers a Physical/Mythical London Show","By Luke Leitch"),
//            Post("https://assets.vogue.com/photos/623b82a65f4b7e2f34fb82fd/4:3/w_640,c_limit/EBPGHK.jpg","Travel","A Travel Guide to Marfa, Texas: America’s Coolest Art Town","By Elise Taylor"),
//        )
//    }
}

object Constants {
    val POSTS_LIST: List<Post> = mutableListOf(
        Post("https://assets.vogue.com/photos/68d17139db2c953463a1c423/4:3/w_960,c_limit/2236128181","Celebrity Style","Dua Lipa Makes the Bullet Bra Work in the Real World","By Hannah Jackson", true),
        Post("https://assets.vogue.com/photos/68d0102ea226facb3a9f1121/4:3/w_960,c_limit/RG11JH-P01_FA25_NikeSKIMS_KK_LOOKBOOK_NS_LOOK_02_MATTE+AKS+IN_OBSIDIAN_0087_v4_FINAL_0917_FINALS-1.jpg","Celebrity Style","Kim Kardashian Introduces NikeSkims—And Shares Her Go-To Exercise, Workout Playlist, and Gym Essentials","By Christian Allaire"),
        Post("https://assets.vogue.com/photos/68d0092e5bf2b341fcfa19a3/4:3/w_960,c_limit/GettyImages-2235479972.jpg","Celebrity Style","The Best Dressed Stars of the Week Nailed Both Casual and Formal Style","By Christian Allaire"),
        Post("https://assets.vogue.com/photos/68cff479792c3d348a3f2cf6/4:3/w_960,c_limit/2235971415","Celebrity Style","It’s Officially Fall: Dua Lipa Has Pants On","By Anna Cafolla"),
        Post("https://assets.vogue.com/photos/68cc303044e21241a87d433d/4:3/w_640,c_limit/20250725_NN_Mapc_Nikon2_0328_1563_v1_SOCIAL_QC.jpg","Magazine","Marc Jacobs and A.P.C.’s Jean Touitou Launch A Capsule Collection","By Olivia Singer"),
        Post("https://assets.vogue.com/photos/68d1706cdb2c953463a1c421/4:3/w_640,c_limit/VO1025_Govan_01.jpg","Magazine","Inside Michael Govan and Katherine Ross’s Mid-Century Los Angeles Marvel","By Dodie Kazanjian, Photography by Alec Soth"),
        Post("https://assets.vogue.com/photos/68d25a279f9b034740504204/4:3/w_640,c_limit/2025056187","Arts","Qween Jean on Creating the Costumes—or ‘the Armor’—for Saturday Church","By Juan A. Ramírez"),
        Post("https://assets.vogue.com/photos/68cd9cd0c0876620b2c8b7f1/4:3/w_640,c_limit/AdobeStock_825423955%20(1)%20copy.jpg","Beauty","Vogue Verified: The Clinique Moisture Surge Is the Tall Drink of Water My 40+ Skin Needs This Fall","By Jenny Berg"),
        Post("https://assets.vogue.com/photos/68d23671a081530d1bfe2dee/4:3/w_640,c_limit/2212837282","Books","Kamala Harris Is Ready for Her Next Chapter","By Vogue"),
        Post("https://assets.vogue.com/photos/5f6a4b098c05df237c3ca185/4:3/w_640,c_limit/MCDEMRE_EC002.jpg","Fashion","30 Years After Empire Records, I Still Want to Dress Like the Cast","By Christian Allaire"),
        Post("https://assets.vogue.com/photos/68d1a885ba99f03bd4a5b02f/4:3/w_640,c_limit/1077381520","Music","Lilith Fair: Building a Mystery Introduces the Iconic Festival to a New Generation","By Laia Garcia-Furtado"),
        Post("https://assets.vogue.com/photos/68d20809feb8acdfa78a92b4/4:3/w_640,c_limit/MMDSHOW_EC002.jpg","TV & Movies","57 Thoughts I Had While Rewatching Showgirls","By Emma Specter"),
        Post("https://assets.vogue.com/photos/68cdb784fa09ffcbc3ec6cd8/4:3/w_640,c_limit/scan_kya_george@condenast.com_2025-08-20-11-24-11%20copy%20(2).jpg","Beauty","These Hair Masks Can Revive Dry, Damaged Ends","By Iman Balagam"),
        Post("https://assets.vogue.com/photos/68d193bfa7001f02c5a02936/4:3/w_640,c_limit/AdobeStock_493364841%20copy.jpg","Wellness","The Latest in Maternal Health Fear Mongering? Tylenol","By Fiorella Valdesolo"),
        Post("https://assets.vogue.com/photos/68d19586fa22ff504eaf4740/4:3/w_640,c_limit/CHAPPELLROAN_CAROLINEXIA_086%20copy.jpg","Fashion","Chappell Roan Fans Brought Chainmail, Sad Clown Makeup, and Cowboy Hats Galore to Her New York Concert","By Hannah Jackson"),
        Post("https://assets.vogue.com/photos/68d1ad3ea7acc3e40fa3df2d/4:3/w_640,c_limit/BurberryLFW_SS26_Backstage_Acielle_04.jpg","Runway","Go Backstage at Burberry, Dilara Findikoglu, and More at the Spring 2026 Shows in London","Photography by Acielle/Style Du Monde"),
        Post("https://assets.vogue.com/photos/68c9f7b00463ee43065ccd62/4:3/w_640,c_limit/fb9cf2f0-a592-11ef-bb50-1f0c63056be5_gallery%20(1)%20copy.jpg","Beauty","Achieve All Your Hair Goals With Vogue’s Top-Ranked Hair Tools","By Kiana Murden and Conçetta Ciarlo"),
        Post("https://assets.vogue.com/photos/68d1627680a6d19a2f7e0f56/4:3/w_640,c_limit/the%20bull.jpg","Travel","The 5 Best Hotels in the Cotswolds, According to Vogue","By Jo Rodgers"),
        Post("https://assets.vogue.com/photos/68d0c14b0bfa06b1dea5d129/4:3/w_640,c_limit/LP-1.jpg","Runway","Harness, Meet Potential: Leo Prothmann Delivers a Physical/Mythical London Show","By Luke Leitch"),
        Post("https://assets.vogue.com/photos/623b82a65f4b7e2f34fb82fd/4:3/w_640,c_limit/EBPGHK.jpg","Travel","A Travel Guide to Marfa, Texas: America’s Coolest Art Town","By Elise Taylor"),
    )
    const val EMPTY_HEART_ICON = "https://cdn-icons-png.flaticon.com/512/158/158722.png"
    const val FULL_HEART_ICON = "https://cdn-icons-png.flaticon.com/512/833/833386.png"

    const val VOGUE_TITLE = "https://1000logos.net/wp-content/uploads/2020/04/Vogue-logo.jpg"
}