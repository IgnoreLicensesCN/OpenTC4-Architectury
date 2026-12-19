#version 120

uniform mat4 ProjMat;
varying vec3 position;

void main()
{
    gl_Position = ProjMat * ModelViewMat * Position;
	position = (gl_ModelViewMatrix * gl_Vertex).xyz;
}