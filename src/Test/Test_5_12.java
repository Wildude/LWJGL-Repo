package src.Test;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL40.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import src.extras.*;
import src.effects.*;
import src.core.*;
import src.geometry.*;
import src.material.*;
import src.math.*;
public class Test_5_12 extends Base{
    public Renderer renderer;
    public Scene scene;
    public Camera camera;
    public Mesh mesh, sphere;
    public MovementRig rig;
    public PostProcessor postprocessor;
    public void initialize()
    {
        renderer = new Renderer();
        scene    = new Scene();
        camera   = new Camera();
        rig = new MovementRig();
        rig.attach( camera );
        rig.setPosition( new Vector(0, 1, 4) );
        scene.add( rig );
        Mesh grid = new GridHelper(10,10, 
       new Vector(1,1,0), new Vector(1,1,1), 2);
        grid.rotateX(-Math.PI/2, true);
        scene.add( grid );
        Mesh axes = new AxesHelper(2, 8);
        axes.translate(0, 0.01, 0, true);
        scene.add( axes );
        Geometry skyGeometry = new SphereGeometry(50);
        Material skyMaterial = new TextureMaterial( 
        new Texture("images/sky.jpg") );
        Mesh sky = new Mesh( skyGeometry, skyMaterial );
        scene.add( sky );
        Geometry grassGeometry = new RectangleGeometry(100, 100);
        //Material grassMaterial = new TextureMaterial( 
        //new Texture("images/grass.jpg") );
        //grassMaterial.uniforms.get("repeatUV").data = new Vector(50,50);
        Mesh grass = new Mesh( grassGeometry, new SurfaceMaterial() );
        grass.material.uniforms.get("useVertexColors").data = 1;
        grass.rotateX(-3.14/2, true);
        scene.add( grass );
        Geometry sphereGeometry = new SphereGeometry();
        Material sphereMaterial = new TextureMaterial( 
        new Texture("images/CS.jpg") );
        sphere = new Mesh( sphereGeometry, sphereMaterial );
        sphere.setPosition( new Vector(0,1,0) );
        scene.add( sphere );
        // set up postprocessing
        postprocessor = new PostProcessor(renderer, scene, 
        camera, null);
        //postprocessor.addEffect( 
        //new TintEffect(new Vector(0,1,0)) );
        //postprocessor.addEffect( new ColorReduceEffect(5) );
        //postprocessor.addEffect( 
        //new PixelateEffect(8, new Vector(800,600)) );
    }
    public void update()
    {
        //mesh.rotateY( 0.0123f, true );
        //mesh.rotateX( 0.0237f, true );
        postprocessor.render();
        rig.update(input, deltaTime);
    }
    // driver method
    public static void main(String[] args)
    {
        try{
            new Test_5_12().run();
        }
        catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
