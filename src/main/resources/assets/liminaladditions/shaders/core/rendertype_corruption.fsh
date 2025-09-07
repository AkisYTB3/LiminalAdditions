#version 150

#moj_import <matrix.glsl>

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

uniform float GameTime;
uniform int EndPortalLayers;

in vec4 texProj0;

const vec3[] CORRUPTION_COLORS = vec3[](
    vec3(1.0, 0.0, 1.0),
    vec3(0.0, 1.0, 1.0),
    vec3(1.0, 1.0, 0.0),
    vec3(1.0, 0.0, 0.0),
    vec3(0.0, 1.0, 0.0),
    vec3(0.0, 0.0, 1.0),
    vec3(1.0, 0.5, 0.0),
    vec3(0.5, 0.0, 1.0),
    vec3(1.0, 0.0, 0.5),
    vec3(0.0, 1.0, 0.5),
    vec3(1.0, 1.0, 1.0),
    vec3(0.0, 0.0, 0.0),
    vec3(0.8, 0.2, 0.8),
    vec3(0.2, 0.8, 0.8),
    vec3(0.8, 0.8, 0.2),
    vec3(0.9, 0.1, 0.1)
);

const mat4 SCALE_TRANSLATE = mat4(
    0.5, 0.0, 0.0, 0.25,
    0.0, 0.5, 0.0, 0.25,
    0.0, 0.0, 1.0, 0.0,
    0.0, 0.0, 0.0, 1.0
);

mat4 corruption_layer(float layer) {

    float time = GameTime * 8.0;
    float layerTime = time * (layer * 1.2 + 1.0) + layer * 37.0;

    mat4 translate = mat4(
        1.0, 0.0, 0.0, 15.0 / (layer + 0.5) + sin(layerTime * 2.7) * 8.0 + cos(time * 1.3) * 4.0,
        0.0, 1.0, 0.0, (5.0 + layer * 1.5) * time * 2.0 + sin(layerTime * 3.1) * 6.0,
        0.0, 0.0, 1.0, cos(layerTime * 1.8) * 5.0 + sin(time * 0.9) * 3.0,
        0.0, 0.0, 0.0, 1.0
    );

    float rotationSpeed = (layer * layer * 12345.0 + layer * 21.0) * 8.0;
    float rotation = radians(rotationSpeed * time * 1.5 + layer * 789.0 + sin(time * 2.0) * 180.0);
    mat2 rotate = mat2_rotate_z(rotation);

    float scaleFactor = (4.0 - layer / 2.0) * (1.0 + sin(time * 3.0 + layer * 5.0) * 0.8 + cos(time * 1.7) * 0.4);
    mat2 scale = mat2(scaleFactor);

    return mat4(scale * rotate) * translate * SCALE_TRANSLATE;
}

out vec4 fragColor;

void main() {

    float colorCycle = sin(GameTime * 20.0) * 0.5 + 0.5;
    int baseColorIndex = int(colorCycle * 16.0) % 16;

    vec3 color = vec3(0.0);
    float totalWeight = 0.0;

    for (int i = 0; i < min(EndPortalLayers, 12); i++) {
        float layer = float(i + 1);

        float layerTimeOffset = layer * 13.0;
        float layerSpeed = 1.0 + layer * 0.3;

        float layerColorShift = sin(GameTime * 15.0 * layerSpeed + layerTimeOffset) * 0.5 + 0.5;
        int colorIndex = (baseColorIndex + i * 3 + int(layerColorShift * 8.0)) % 16;

        mat4 transform = corruption_layer(layer);
        vec4 sampleCoord = texProj0 * transform;

        vec2 distortion = texture(Sampler1, sampleCoord.xy * 3.0 + vec2(GameTime * 5.0)).rg;
        distortion = distortion * 2.0 - 1.0;
        sampleCoord.xy += distortion * 0.2;

        vec3 layerColor = textureProj(Sampler1, sampleCoord).rgb;
        layerColor += textureProj(Sampler1, sampleCoord + vec4(0.1, 0.1, 0.0, 0.0)).rgb * 0.5;
        layerColor += textureProj(Sampler1, sampleCoord + vec4(-0.1, 0.1, 0.0, 0.0)).rgb * 0.5;

        float layerPulse = sin(GameTime * 12.0 * layerSpeed + layer * 7.0) * 0.4 + 0.6;
        float weight = (1.0 / layer) * layerPulse;

        color += layerColor * CORRUPTION_COLORS[colorIndex] * weight;
        totalWeight += weight;
    }

    if (totalWeight > 0.0) {
        color /= totalWeight;
    }

    float megaPulse = sin(GameTime * 25.0) * 0.3 + sin(GameTime * 40.0) * 0.2 + 0.8;
    color *= megaPulse;

    float invert = step(0.7, fract(GameTime * 10.0));
    color = mix(color, 1.0 - color, invert);

    vec3 colorShift = vec3(
        sin(GameTime * 18.0) * 0.3,
        sin(GameTime * 22.0 + 1.0) * 0.3,
        sin(GameTime * 16.0 + 2.0) * 0.3
    );
    color += colorShift * 0.2;

    color = clamp(color * 1.5 - 0.25, 0.0, 1.0);

    float flash = step(0.95, fract(GameTime * 30.0));
    color = mix(color, vec3(1.0), flash * 0.8);

    fragColor = vec4(color, 0.95);
}